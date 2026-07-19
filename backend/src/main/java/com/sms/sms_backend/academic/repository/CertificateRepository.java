package com.sms.sms_backend.academic.repository;

import com.sms.sms_backend.academic.entity.Certificate;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CertificateRepository extends JpaRepository<Certificate, Long> {
}
