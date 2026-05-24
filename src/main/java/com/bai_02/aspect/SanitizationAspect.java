package com.bai_02.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class SanitizationAspect {

    @Around("""
        execution(* com.bai_02.service.TicketService.bookTicket(..))
    """)
    public Object sanitizeData(ProceedingJoinPoint joinPoint)
            throws Throwable {

        Object[] args = joinPoint.getArgs();

        String passengerName = (String) args[1];

        passengerName = passengerName
                .trim()
                .toUpperCase();

        // thay đổi tham số cũ
        args[1] = passengerName;

        System.out.println("Tên sau chuẩn hóa: " + passengerName);

        // truyền args mới vào method
        return joinPoint.proceed(args);
    }
}