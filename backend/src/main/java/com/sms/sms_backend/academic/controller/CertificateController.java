package com.sms.sms_backend.academic.controller;

import com.sms.sms_backend.academic.service.CertificateRequestService;
import com.sms.sms_backend.academic.service.CertificateRequestService.CertificateApiRecord;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/certificates")
public class CertificateController {

    private final CertificateRequestService certificateRequestService;

    public CertificateController(CertificateRequestService certificateRequestService) {
        this.certificateRequestService = certificateRequestService;
    }

    @GetMapping
    public List<CertificateApiRecord> findAll() {
        return certificateRequestService.findAll();
    }

    @GetMapping("/{id}")
    public CertificateApiRecord findById(@PathVariable Long id) {
        return certificateRequestService.findById(id);
    }

    @PostMapping
    public CertificateApiRecord create(@RequestBody CertificateApiRecord request) {
        return certificateRequestService.create(request);
    }

    @PutMapping("/{id}")
    public CertificateApiRecord update(@PathVariable Long id, @RequestBody CertificateApiRecord request) {
        return certificateRequestService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        certificateRequestService.delete(id);
    }
}
