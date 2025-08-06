package com.example.qrcode.controller;

import com.example.qrcode.dto.QrRequest;
import com.example.qrcode.service.QrCodeService;
import com.example.qrcode.service.VietQrService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/qr")
@RequiredArgsConstructor
public class QrCodeController {

    private final QrCodeService qrService;
    private final VietQrService vietQrService;

    @PostMapping("/vietqr")
    public ResponseEntity<Map<String, Object>> createQr(@RequestBody Map<String, Integer> req) {
        int amount = req.getOrDefault("amount", 0);
        if (amount <= 0) return ResponseEntity.badRequest().body(Map.of("error", "Invalid amount"));

        Map<String, Object> data = vietQrService.generateVietQrCode(amount);
        return ResponseEntity.ok(data);
    }

    @PostMapping("/url")
    public ResponseEntity<String> getQrUrl(@RequestBody QrRequest data) {
        return ResponseEntity.ok(qrService.generateQrCodeUrl(data));
    }

    @PostMapping("/base64")
    public ResponseEntity<String> getQrBase64(@RequestBody QrRequest data) {
        return ResponseEntity.ok(qrService.generateQrCodeBase64(data));
    }
}
