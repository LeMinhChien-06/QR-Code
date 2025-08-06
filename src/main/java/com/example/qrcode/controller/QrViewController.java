package com.example.qrcode.controller;

import com.example.qrcode.dto.QrRequest;
import com.example.qrcode.utils.QrUtils;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Controller
@RequiredArgsConstructor
public class QrViewController {

    private final QrUtils qrUtils;

    @GetMapping("/view-vietqr")
    public String viewVietQr(Model model) {
        return "vietqr";
    }

    @GetMapping("/view")
    public String viewQr(Model model) {
        System.out.println("✅ Đã vào controller");

        QrRequest qr = new QrRequest();
        qr.setName("Chiến đẹp trai");
        qr.setEmail("chien@example.com");
        qr.setPhone("0987654321");

        String qrBase64 = qrUtils.generateQrCodeBase64(qrUtils.prettyObject(qr));
        model.addAttribute("qrImage", qrBase64);
        model.addAttribute("data", qr);

        return "test";
    }

}
