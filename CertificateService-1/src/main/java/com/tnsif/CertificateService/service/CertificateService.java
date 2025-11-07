package com.tnsif.CertificateService.service;



import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tnsif.CertificateService.entity.Certificate;
import com.tnsif.CertificateService.repository.CertificateRepository;

@Service
public class CertificateService {

    @Autowired
    private CertificateRepository repository;

    // 1. List all certificates
    public List<Certificate> listAll() {
        return repository.findAll();
    }

    // 2. Get certificate by ID
    public Certificate getCertificateById(int id) {
        Optional<Certificate> cert = repository.findById(id);
        return cert.orElse(null);
    }

    // 3. Add new certificate
    public Certificate addCertificate(Certificate certificate) {
        return repository.save(certificate);
    }

    // 4. Update certificate
    public Certificate updateCertificate(Certificate certificate) {
        return repository.save(certificate);
    }

    // 5. Delete certificate
    public void deleteCertificate(int id) {
        repository.deleteById(id);
    }
}

