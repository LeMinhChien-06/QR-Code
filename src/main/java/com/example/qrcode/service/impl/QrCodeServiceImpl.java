package com.example.qrcode.service.impl;

import com.example.qrcode.dto.QrRequest;
import com.example.qrcode.service.QrCodeService;
import com.example.qrcode.utils.QrUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class QrCodeServiceImpl implements QrCodeService {

    private final QrUtils qrUtils;

    @Override
    public String generateQrCodeUrl(QrRequest data) {
        String json = qrUtils.prettyObject(data);
        return qrUtils.generateQrCodeToFile(json);
    }

    @Override
    public String generateQrCodeBase64(QrRequest data) {
        String json = qrUtils.prettyObject(data);
        return qrUtils.generateQrCodeBase64(json);
    }
}
