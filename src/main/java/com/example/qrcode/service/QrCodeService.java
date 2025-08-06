package com.example.qrcode.service;

import com.example.qrcode.dto.QrRequest;

public interface QrCodeService {
    String generateQrCodeUrl(QrRequest data);

    String generateQrCodeBase64(QrRequest data);
}
