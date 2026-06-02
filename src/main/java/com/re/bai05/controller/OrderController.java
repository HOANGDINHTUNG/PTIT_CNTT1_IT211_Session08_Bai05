package com.re.bai05.controller;

import com.re.bai05.dto.OrderRequest;
import com.re.bai05.model.StockOrder;
import com.re.bai05.service.PlaceOrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final PlaceOrderService placeOrderService;

    @PostMapping("/place")
    public ResponseEntity<StockOrder> placeOrder(
            @RequestHeader(value = "X-User", required = true) String username,
            @Valid @RequestBody OrderRequest request) {

        StockOrder savedOrder = placeOrderService.placeOrder(request, username);
        return ResponseEntity.ok(savedOrder);
    }
}
