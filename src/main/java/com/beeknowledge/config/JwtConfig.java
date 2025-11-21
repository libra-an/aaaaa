package com.beeknowledge.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties(prefix = "jwt")
@Data
public class JwtConfig {

    // Secret key dùng để ký JWT (nên lưu trong environment variable)
    private String secret;

    // Thời gian hết hạn access token (ms)
    private Long expiration;

    // Thời gian hết hạn refresh token (ms)
    private Long refreshExpiration;

    // Tên ứng dụng phát hành token
    private String issuer;
}
