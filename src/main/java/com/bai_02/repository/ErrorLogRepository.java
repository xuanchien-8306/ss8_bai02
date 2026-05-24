package com.bai_02.repository;

import com.bai_02.entity.ErrorLog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ErrorLogRepository
        extends JpaRepository<ErrorLog, Long> {
}
