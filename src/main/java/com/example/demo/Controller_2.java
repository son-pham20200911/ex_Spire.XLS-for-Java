package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api")
public class Controller_2 {

    @Autowired
    private PdfStaticService pdfStaticService;

    @PostMapping("/convert-excel-to-pdf")
    public ResponseEntity<InputStreamResource> convertCustomFile(@RequestParam("file") MultipartFile file) {
        try {
            // Lấy InputStream trực tiếp từ file upload
            var pdfStream = pdfStaticService.convertExcelToPdf(file.getInputStream());

            HttpHeaders headers = new HttpHeaders();
            // Đặt tên file đầu ra dựa trên tên file gốc
            headers.add("Content-Disposition", "attachment; filename=converted_report.pdf");

            return ResponseEntity.ok()
                    .headers(headers)
                    .contentType(MediaType.APPLICATION_PDF)
                    .body(new InputStreamResource(pdfStream));

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().build();
        }
    }
}