package com.example.qrcode.utils;

import com.example.qrcode.config.QrCodeConfig;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.WriterException;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Base64;
import java.util.UUID;
@Component
@RequiredArgsConstructor
public class QrUtils {

    private final QrCodeConfig qrCodeConfig;

    public String prettyObject(Object object) {
        try {
            ObjectMapper objectMapper = new ObjectMapper();
            return objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(object);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }

    // Trả về URL ảnh QR được lưu thành file
    public String generateQrCodeToFile(String data) {
        try {
            Path uploadPath = Paths.get(qrCodeConfig.getQrStoragePath());
            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }

            String fileName = UUID.randomUUID().toString().substring(0, 8) + ".png";

            Path filePath = uploadPath.resolve(fileName);

            QRCodeWriter qrCodeWriter = new QRCodeWriter();
            BitMatrix bitMatrix = qrCodeWriter.encode(data, BarcodeFormat.QR_CODE,
                    qrCodeConfig.getQrImageSize(),
                    qrCodeConfig.getQrImageSize());

            MatrixToImageWriter.writeToPath(bitMatrix, "png", filePath);

            return qrCodeConfig.getQrBaseUrl() + "/" + fileName;

        } catch (IOException | WriterException e) {
            throw new RuntimeException("QR code generation failed", e);
        }
    }

    // Trả về chuỗi base64 để gắn vào <img src="...">
    public String generateQrCodeBase64(String data) {
        try {
            QRCodeWriter qrCodeWriter = new QRCodeWriter();
            BitMatrix bitMatrix = qrCodeWriter.encode(data, BarcodeFormat.QR_CODE,
                    qrCodeConfig.getQrImageSize(),
                    qrCodeConfig.getQrImageSize());

            ByteArrayOutputStream os = new ByteArrayOutputStream();
            MatrixToImageWriter.writeToStream(bitMatrix, "png", os);

            byte[] qrBytes = os.toByteArray();
            String base64 = Base64.getEncoder().encodeToString(qrBytes);
            return "data:image/png;base64," + base64;

        } catch (WriterException | IOException e) {
            throw new RuntimeException("QR code base64 generation failed", e);
        }
    }
}
