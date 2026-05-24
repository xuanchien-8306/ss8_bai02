package com.bai_02.aspect;

import com.bai_02.entity.ErrorLog;
import com.bai_02.repository.ErrorLogRepository;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Aspect
@Component
@RequiredArgsConstructor
public class FailureLoggingAspect {

    private final ErrorLogRepository errorLogRepository;

    @AfterThrowing(
            pointcut = """
            execution(* com.bai_02.service.*.*(..))
            """,
            throwing = "ex"
    )
    public void logError(Exception ex) {

        ErrorLog log = ErrorLog.builder()
                .timestamp(LocalDateTime.now())
                .methodName("SERVICE_METHOD")
                .exceptionMessage(ex.getMessage())
                .build();

        errorLogRepository.save(log);

        System.out.println("Đã lưu log lỗi");
    }
}