package com.re.bai05.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import lombok.extern.slf4j.Slf4j;
import java.util.Arrays;

@Aspect
@Order(1)
@Component
@Slf4j
public class LoggingAspect {

    @Before("execution(* com.re.bai05.service.PlaceOrderService.placeOrder(..))")
    public void logOrderRequest(JoinPoint joinPoint) {
        log.info("Receiving placeOrder request with args: {}", Arrays.toString(joinPoint.getArgs()));
    }
}
