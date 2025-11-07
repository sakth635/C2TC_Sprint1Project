package com.tnsif.CertificateService.controller;



import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.tnsif.CertificateService.entity.Certificate;
import com.tnsif.CertificateService.service.CertificateService;

@RestController
@RequestMapping("/certificate")
public class CertificateController {

    @Autowired
    private CertificateService service;

    @GetMapping("/all")
    public List<Certificate> getAllCertificates() {
        return service.listAll();
    }

    @GetMapping("/{id}")
    public Certificate getCertificateById(@PathVariable int id) {
        return service.getCertificateById(id);
    }

    @PostMapping("/add")
    public Certificate addCertificate(@RequestBody Certificate certificate) {
        return service.addCertificate(certificate);
    }

    @PutMapping("/update")
    public Certificate updateCertificate(@RequestBody Certificate certificate) {
        return service.updateCertificate(certificate);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteCertificate(@PathVariable int id) {
        service.deleteCertificate(id);
        return "Certificate deleted with ID: " + id;
    }
}
