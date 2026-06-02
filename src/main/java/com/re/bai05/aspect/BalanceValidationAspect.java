package com.re.bai05.aspect;

import com.re.bai05.dto.OrderRequest;
import com.re.bai05.exception.InsufficientFundsException;
import com.re.bai05.model.AccountBalance;
import com.re.bai05.repository.AccountBalanceRepository;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Aspect
@Order(3)
@Component
@RequiredArgsConstructor
public class BalanceValidationAspect {

    private final AccountBalanceRepository accountBalanceRepository;

    @Before("execution(* com.re.bai05.service.PlaceOrderService.placeOrder(..))")
    public void validateBalance(JoinPoint joinPoint) {
        Object[] args = joinPoint.getArgs();
        OrderRequest request = null;
        String username = null;

        for (Object arg : args) {
            if (arg instanceof OrderRequest) {
                request = (OrderRequest) arg;
            } else if (arg instanceof String) {
                username = (String) arg;
            }
        }

        if (request != null && username != null && "BUY".equalsIgnoreCase(request.getOrderType())) {
            double requiredAmount = request.getQuantity() * request.getPrice();
            
            AccountBalance account = accountBalanceRepository.findById(username)
                .orElseThrow(() -> new InsufficientFundsException("Không tìm thấy tài khoản để kiểm tra số dư."));
                
            if (account.getCashAvailable() < requiredAmount) {
                throw new InsufficientFundsException("Số dư không đủ để thực hiện giao dịch (cần " + requiredAmount + ").");
            }
        }
    }
}
