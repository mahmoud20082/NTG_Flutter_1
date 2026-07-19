package com.sms.sms_backend.system.repository;

import com.sms.sms_backend.system.entity.Admin;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AdminRepository extends JpaRepository<Admin, Long> {
    boolean existsByUserId(Long userId);
}
