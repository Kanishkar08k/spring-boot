// CertificateController.java
package com.examly.springapp.controller;

import com.examly.springapp.model.Certificate;
import com.examly.springapp.service.CertificateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.nio.charset.StandardCharsets;
import java.util.Optional;

@RestController
public class CertificateController {

    @Autowired
    private CertificateService service;

    @PostMapping("/certificates")
    public ResponseEntity<String> createCertificate(@RequestBody Certificate request) {
        Certificate saved = service.saveCertificate(request);
        // Return plain token (string), not JSON
        return ResponseEntity.ok(saved.getToken());
    }

    @GetMapping("/certificates/{token}/download")
    public ResponseEntity<byte[]> downloadCertificate(@PathVariable String token) {
        Optional<Certificate> certOpt = service.getCertificateByToken(token);
        String content = certOpt.map(cert ->
                "Certificate for " + cert.getStudentName() + " - " + cert.getCourseName() +
                        " issued on " + cert.getIssueDate()
        ).orElse("Dummy Certificate - Invalid Token");

        byte[] pdfBytes = ("%PDF-1.4\n" + content + "\n%%EOF").getBytes(StandardCharsets.UTF_8);
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_PDF);
        headers.add("Content-Disposition", "attachment; filename=certificate.pdf"); // no quotes
        return new ResponseEntity<>(pdfBytes, headers, HttpStatus.OK);
    }
}
