package org.example.ss9_bt5.aspect;

import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@Aspect
public class SystemFailureMonitorAspect {
    private static final Logger logger = LoggerFactory.getLogger(SystemFailureMonitorAspect.class);
    @AfterThrowing(pointcut = "execution(* org.example.ss9_bt5.service.*.*(..))", throwing = "ex")
    public void monitorSystemFailure(Exception ex) {
        String requestId = UUID.randomUUID().toString();
        MDC.put("requestId", requestId);
        try {
            logger.error("Phát hiện lỗi hệ thống! RequestId: {}, Message: {}", requestId, ex.getMessage());
        } finally {
            MDC.clear();
        }
    }
}
