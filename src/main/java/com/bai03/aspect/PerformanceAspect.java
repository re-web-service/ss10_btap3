package com.bai03.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class PerformanceAspect {

    @Around(
            "execution(* com.bai03.service.InventoryService.*(..))"
    )
    public Object measure(
            ProceedingJoinPoint joinPoint
    ) throws Throwable {

        long start = System.currentTimeMillis();

        try {

            Object result = joinPoint.proceed();

            long end = System.currentTimeMillis();

            long executionTime = end - start;

            log.info(
                    "Hàm {} chạy mất {} ms",
                    joinPoint.getSignature().getName(),
                    executionTime
            );

            if (executionTime > 500) {

                log.warn(
                        "[Performance Alert] Hàm {} quá chậm ({} ms)",
                        joinPoint.getSignature().getName(),
                        executionTime
                );
            }

            return result;

        } catch (Exception e) {

            log.warn(
                    "Exception tại {} : {}",
                    joinPoint.getSignature().getName(),
                    e.getMessage()
            );

            throw e;
        }
    }
}

