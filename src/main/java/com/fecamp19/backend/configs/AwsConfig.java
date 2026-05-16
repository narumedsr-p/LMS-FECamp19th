package com.fecamp19.backend.configs;

import io.awspring.cloud.autoconfigure.core.AwsClientCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import software.amazon.awssdk.core.client.config.ClientOverrideConfiguration;
import software.amazon.awssdk.services.s3.S3ClientBuilder;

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
}
