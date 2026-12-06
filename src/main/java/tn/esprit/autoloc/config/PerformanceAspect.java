package tn.esprit.autoloc.config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;



// I DID ADD THIS TO THE WORD AOP FILE OKKK , U NEED ONLY TO ADD THE TEST
@Aspect
@Component
@Slf4j
public class PerformanceAspect {
    @Around("execution(* tn.esprit.autoloc.service.*.*(..))")
    public Object measurePerformance(ProceedingJoinPoint joinPoint)
            throws Throwable {

        String methodName = joinPoint.getSignature().getName();

        long debut = System.currentTimeMillis();

        Object result = joinPoint.proceed();

        long end = System.currentTimeMillis();

        long duration = end - debut;

        log.info("METHODE : {}", methodName);
        log.info("TEMPS EXECUTION : {} ms", duration);

        if (duration > 1000) {
            log.warn("ALERTE : la methode {} est lente !",
                    methodName);
        }

        return result;
    }
}

