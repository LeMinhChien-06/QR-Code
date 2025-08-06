package com.example.qrcode.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Data
@Configuration
@ConfigurationProperties(prefix = "vietqr")
public class VietQrConfig {
    private String bankId;
    private String accountNo;
    private String accountName;
}
