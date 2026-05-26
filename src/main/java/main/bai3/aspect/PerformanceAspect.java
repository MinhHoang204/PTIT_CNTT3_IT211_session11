package main.bai3.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class PerformanceAspect {
    @Around(
            "execution(* com.example.inventory.service.impl.InventoryServiceImpl.*(..))"
    )
    public Object measureExecutionTime(
            ProceedingJoinPoint joinPoint
    ) throws Throwable {
        long start = System.currentTimeMillis();
        try {
            Object result = joinPoint.proceed();
            long executionTime =
                    System.currentTimeMillis() - start;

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

        } catch (IllegalArgumentException e) {
            log.warn(
                    "Lỗi nghiệp vụ tại hàm {}: {}",
                    joinPoint.getSignature().getName(),
                    e.getMessage()
            );

            throw e;

        } catch (Exception e) {
            log.error(
                    "Lỗi hệ thống tại hàm {}",
                    joinPoint.getSignature().getName(),
                    e
            );

            throw e;
        }
    }
}