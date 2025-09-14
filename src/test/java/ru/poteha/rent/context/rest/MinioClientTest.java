package ru.poteha.rent.context.rest;

import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.openapitools.api.MinioClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.io.Resource;
import ru.poteha.rent.context.rest.property.MinioProperties;

@Slf4j
@SpringBootTest(
        classes = RestConfiguration.class,
        properties = {
                "spring.minio.base-uri=https://s3.twcstorage.ru",
                "spring.minio.access-key=4R6NDD8G8BBNXEKWSLOB",
                "spring.minio.secret-key=4uIjmw8YrM24B3RvEH6SHw3DMQ4fOqAr1LS1SA2t",
                "spring.minio.region=ru-1",
        }
)
@EnableConfigurationProperties(
        MinioProperties.class
)
class MinioClientTest {

    @Autowired
    MinioClient client;

    @Value("classpath:minio_upload.jpg")
    Resource image;

//    @Test
    void uploadObject() {
        client.uploadObject(
                "8df7f05e-poteha-dev-s3",
                "test.png",
                image
        );
    }

}