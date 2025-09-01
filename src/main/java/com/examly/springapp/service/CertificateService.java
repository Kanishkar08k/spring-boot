package com.examly.springapp.service;

import com.examly.springapp.model.Certificate;
import com.examly.springapp.repository.CertificateRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class CertificateService {

    private final CertificateRepository repository;

    public CertificateService(CertificateRepository repository) {
        this.repository = repository;
    }

    public List<Certificate> getAllCertificates() {
        return repository.findAll();
    }

    public Certificate saveCertificate(Certificate certificate) {
        certificate.setToken(UUID.randomUUID().toString());
        certificate.setIssueDate(LocalDate.now().toString());
        return repository.save(certificate);
    }

    public Optional<Certificate> getCertificateByToken(String token) {
        return repository.findByToken(token);
    }
}
