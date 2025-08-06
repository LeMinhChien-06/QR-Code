package com.example.qrcode.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Data
@Configuration
@ConfigurationProperties(prefix = "app")
public class QrCodeConfig {
    private String qrStoragePath;
    private String qrBaseUrl;
    private int qrImageSize;
}
