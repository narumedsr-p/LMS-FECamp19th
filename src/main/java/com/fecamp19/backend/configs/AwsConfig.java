package com.fecamp19.backend.configs;

import io.awspring.cloud.autoconfigure.core.AwsClientCustomizer;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import software.amazon.awssdk.auth.credentials.AwsCredentialsProvider;
import software.amazon.awssdk.core.client.config.ClientOverrideConfiguration;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.s3.S3ClientBuilder;
import software.amazon.awssdk.services.s3.presigner.S3Presigner;

import java.time.Duration;

@Configuration
public class AwsConfig {

    @Bean
    public AwsClientCustomizer<S3ClientBuilder> s3ClientCustomizer() {
        return new AwsClientCustomizer<>() {
            @Override
            public ClientOverrideConfiguration overrideConfiguration() {
                return ClientOverrideConfiguration.builder()
                        .apiCallTimeout(Duration.ofSeconds(4))
                        .apiCallAttemptTimeout(Duration.ofSeconds(4))
                        .build();
            }
        };
    }

    @Bean
    public S3Presigner s3Presigner(
            AwsCredentialsProvider credentialsProvider,
            @Value("${spring.cloud.aws.region.static}") String region) {
        return S3Presigner.builder()
                .credentialsProvider(credentialsProvider)
                .region(Region.of(region))
                .build();
    }
}
