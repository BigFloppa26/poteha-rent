package ru.poteha.rent.context.web.stdconverter;

import com.fasterxml.jackson.databind.util.StdConverter;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.codec.digest.HmacUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.jackson.JsonComponent;
import org.springframework.util.MultiValueMap;
import org.springframework.web.util.UriComponentsBuilder;
import ru.poteha.rent.context.rest.property.MinioProperties;

import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Map;
import java.util.TreeMap;

import static java.net.URLEncoder.encode;
import static org.apache.commons.codec.digest.DigestUtils.sha256Hex;
import static org.apache.commons.codec.digest.HmacAlgorithms.HMAC_SHA_256;
import static ru.poteha.rent.context.rest.property.MinioProperties.*;

@Slf4j
@JsonComponent
@NoArgsConstructor
public class MinioPreSignedConverter extends StdConverter<URI, URI> {

    @Autowired
    protected MinioProperties prop;

    @Override
    public URI convert(URI uri) {
        var date = ZonedDateTime.now(ZoneOffset.UTC);
        var scope = date.format(ISO_DATE) + "Z/" + prop.getRegion() + "/s3/aws4_request";
        var params = new TreeMap<String, String>(Comparator.naturalOrder()) {{
            put(X_AMZ_CREDENTIAL, encode(prop.getAccessKey() + "/" + scope, StandardCharsets.UTF_8));
            put(X_AMZ_EXPIRES, Long.toString(prop.getExpires().toSeconds()));
            put(X_AMZ_DATE, date.format(ISO_8601));
            put(X_AMZ_SIGNED_HEADERS, "host");
            put(X_AMZ_ALGORITHM, ALGORITHM);
        }};

        var signature = new HmacUtils(HMAC_SHA_256, signatureKey(scope)).hmacHex(
                signatureStr(date.format(ISO_8601), scope, createCanonicalRequest(uri, params))
        );
        return UriComponentsBuilder.fromUri(uri)
                .queryParams(MultiValueMap.fromSingleValue(params))
                .queryParam(X_AMZ_SIGNATURE, signature)
                .build(true)
                .toUri();
    }

    byte[] signatureKey(String scope) {
        return Arrays.stream(scope.split("/")).reduce(
                "AWS4%s".formatted(prop.getSecretKey()).getBytes(),
                (b, s) -> new HmacUtils(HMAC_SHA_256, b).hmac(s),
                (b1, b2) -> b2
        );
    }

    String signatureStr(String isoDate, String scope, String cr) {
        return "%s\n%s\n%s\n%s".formatted(ALGORITHM, isoDate, scope, sha256Hex(cr.getBytes()));
    }

    String createCanonicalRequest(URI uri, Map<String, String> queryParams) {
        return createCanonicalRequest(uri.getPath(), encodeQueryParams(queryParams), uri.getHost());
    }

    String createCanonicalRequest(String path, String query, String host) {
        return "GET\n%s\n%s\nhost:%s\n\nhost\nUNSIGNED-PAYLOAD".formatted(path, query, host);
    }

    String encodeQueryParams(Map<String, String> queryParams) {
        var query = UriComponentsBuilder.newInstance();
        queryParams.forEach(query::queryParam);
        return query.build().getQuery();
    }

}
