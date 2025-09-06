package ru.poteha.rent.context.client;

import lombok.extern.slf4j.Slf4j;

import org.openapitools.api.MinioClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.support.RestClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;
import ru.poteha.rent.context.client.minio.MinioClientHttpRequestInterceptor;

import java.net.URI;

@Slf4j
@Configuration
public class RestConfiguration {

    @Bean
    MinioClient minioClient(@Value("${spring.minio.uri}") URI uri, MinioClientHttpRequestInterceptor interceptor) {
        var restClient = RestClient.builder()
                .requestInterceptor(interceptor)
                .baseUrl(uri)
                .build();
        return builderFor(restClient).createClient(MinioClient.class);
    }

    private HttpServiceProxyFactory builderFor(RestClient restClient) {
        return builderFor(RestClientAdapter.create(restClient));
    }

    private HttpServiceProxyFactory builderFor(RestClientAdapter adapter) {
        return HttpServiceProxyFactory.builderFor(adapter).build();
    }
}