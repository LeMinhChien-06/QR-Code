package com.example.qrcode.service.impl;

import com.example.qrcode.config.VietQrConfig;
import com.example.qrcode.service.VietQrService;
import com.example.qrcode.utils.QrUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class VietQrServiceImpl implements VietQrService {

    private final VietQrConfig vietQrConfig;

    @Override
    public Map<String, Object> generateVietQrCode(int amount) {
        String message = "MC" + generateRandomCode();
        String qrUrl = generateVietQrPayload(vietQrConfig.getAccountNo(), vietQrConfig.getAccountName(), vietQrConfig.getBankId(), amount, message);

        Map<String, Object> data = new HashMap<>();
        data.put("qrUrl", qrUrl);
        data.put("accountName", vietQrConfig.getAccountName());
        data.put("accountNo", vietQrConfig.getAccountNo());
        data.put("bankId", vietQrConfig.getBankId());
        data.put("amount", amount);
        data.put("message", message);
        data.put("timestamp", LocalDateTime.now().toString());

        return data;
    }

    private String generateRandomCode() {
        return String.valueOf(System.currentTimeMillis()).substring(5);
    }

    private String generateVietQrPayload(String accountNo, String accountName, String bankId, int amount, String message) {
        return "https://img.vietqr.io/image/" + bankId + "-" + accountNo + "-qr_only.png"
                + "?amount=" + amount
                + "&addInfo=" + message
                + "&accountName=" + URLEncoder.encode(accountName, StandardCharsets.UTF_8);
    }
}
