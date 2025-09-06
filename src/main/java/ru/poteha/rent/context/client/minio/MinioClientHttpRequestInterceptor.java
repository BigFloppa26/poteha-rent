package ru.poteha.rent.context.client.minio;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpRequest;
import org.springframework.http.client.ClientHttpRequestExecution;
import org.springframework.http.client.ClientHttpRequestInterceptor;
import org.springframework.http.client.ClientHttpResponse;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Component;
import org.springframework.util.DigestUtils;
import org.springframework.util.MultiValueMap;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

import static java.time.format.DateTimeFormatter.BASIC_ISO_DATE;
import static org.springframework.http.HttpHeaders.AUTHORIZATION;

@Slf4j
@Component
public class MinioClientHttpRequestInterceptor implements ClientHttpRequestInterceptor {

    private static final DateTimeFormatter AMZ_DATE_FORMAT = DateTimeFormatter.ofPattern("yyyyMMdd'T'HHmmss'Z'");
    private static final String ALGORITHM = "AWS4-HMAC-SHA256";

    @Value("${spring.minio.region}")
    protected String region;
    @Value("${spring.minio.access-key}")
    protected String accessKey;
    @Value("${spring.minio.secret-key}")
    protected String secretKey;

    private final Mac sha256Mac;
    private final MessageDigest sha256Digest;

    public MinioClientHttpRequestInterceptor() throws NoSuchAlgorithmException {
        this.sha256Digest = MessageDigest.getInstance("SHA-256");
        this.sha256Mac = Mac.getInstance("HmacSHA256");
    }

    @NonNull
    @Override
    public ClientHttpResponse intercept(@NonNull HttpRequest request,
                                        @NonNull byte[] body,
                                        @NonNull ClientHttpRequestExecution execution) throws IOException {
        signS3Request(request, ZonedDateTime.now(ZoneOffset.UTC), body);
        return execution.execute(request, body);
    }

    void signS3Request(HttpRequest request, ZonedDateTime currentDateTime, byte[] body) {

        var headers = new TreeMap<String, String>(Comparator.naturalOrder()) {{
            put("host", request.getURI().getHost());
            put("x-amz-date", currentDateTime.format(AMZ_DATE_FORMAT));
            put("content-md5", Base64.getEncoder().encodeToString(DigestUtils.md5Digest(body)));
            put("x-amz-content-sha256", calculateSha256Hex(body));
        }};

        var signedHeaders = new StringBuilder();
        var canonicalHeaders = new StringBuilder();
        headers.forEach((key, value) -> {
            canonicalHeaders.append(key).append(":").append(value.trim()).append("\n");
            signedHeaders.append(key).append(";");
        });

        var canonicalRequest = String.join("\n",
                request.getMethod().name(),
                Optional.of(request.getURI().getPath()).orElse("/"),
                "",
                canonicalHeaders.toString(),
                signedHeaders.toString(),
                calculateSha256Hex(body)
        );

        var stringToSign = String.join("\n",
                ALGORITHM,
                currentDateTime.format(AMZ_DATE_FORMAT),
                currentDateTime.format(BASIC_ISO_DATE) + "/" + region + "/s3/aws4_request",
                calculateSha256Hex(canonicalRequest.getBytes(StandardCharsets.UTF_8))
        );

        var signingKey = getSignatureKey(this.secretKey, currentDateTime.format(BASIC_ISO_DATE));
        var signature = HexFormat.of().formatHex(hmacSHA256(signingKey, stringToSign));

        request.getHeaders().putAll(MultiValueMap.fromSingleValue(headers));

        request.getHeaders().set(AUTHORIZATION, String.format(
                ALGORITHM + " Credential=%s/%s, SignedHeaders=%s, Signature=%s",
                this.accessKey, currentDateTime.format(BASIC_ISO_DATE) + "/" + region + "/s3/aws4_request",
                signedHeaders, signature));
    }

    private byte[] getSignatureKey(String key, String dateStamp) {
        var kSecret = ("AWS4" + key).getBytes(StandardCharsets.UTF_8);
        var kDate = hmacSHA256(kSecret, dateStamp);
        var kRegion = hmacSHA256(kDate, region);
        var kService = hmacSHA256(kRegion, "s3");
        return hmacSHA256(kService, "aws4_request");
    }

    private byte[] hmacSHA256(byte[] key, String data) {
        try {
            sha256Mac.init(new SecretKeySpec(key, "HmacSHA256"));
            return sha256Mac.doFinal(data.getBytes(StandardCharsets.UTF_8));
        } catch (Exception e) {
            throw new RuntimeException("Failed to calculate HMAC-SHA256", e);
        }
    }

    public String calculateSha256Hex(byte[] data) {
        return HexFormat.of().formatHex(sha256Digest.digest(data == null ? new byte[0] : data));
    }
}