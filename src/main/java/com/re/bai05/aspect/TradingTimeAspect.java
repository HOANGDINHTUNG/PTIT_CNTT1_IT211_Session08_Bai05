package com.re.bai05.aspect;

import com.re.bai05.exception.MarketClosedException;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.time.LocalTime;

@Aspect
@Order(2)
@Component
public class TradingTimeAspect {

    @Before("execution(* com.re.bai05.service.PlaceOrderService.placeOrder(..))")
    public void checkTradingTime() {
        LocalTime now = LocalTime.now();
        LocalTime startTrading = LocalTime.of(9, 0);
        LocalTime endTrading = LocalTime.of(15, 0);

        if (now.isBefore(startTrading) || now.isAfter(endTrading)) {
            throw new MarketClosedException("Sàn chứng khoán đóng cửa. Chỉ có thể đặt lệnh trong khoảng 09:00 - 15:00.");
        }
    }
}
