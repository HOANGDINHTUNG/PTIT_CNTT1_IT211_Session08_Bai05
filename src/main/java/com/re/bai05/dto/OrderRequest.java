package com.re.bai05.dto;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class OrderRequest {

    @NotNull(message = "Stock code is required")
    @Pattern(regexp = "^[A-Z]{3}$", message = "Stock code must be exactly 3 uppercase letters")
    private String stockCode;

    @NotNull(message = "Quantity is required")
    @Min(value = 100, message = "Quantity must be at least 100")
    private Integer quantity;

    @NotNull(message = "Price is required")
    @Min(value = 0, message = "Price must be positive")
    private Double price;

    @NotNull(message = "Order type is required")
    @Pattern(regexp = "^(BUY|SELL)$", message = "Order type must be BUY or SELL")
    private String orderType;

    @AssertTrue(message = "Quantity must be a multiple of 100")
    public boolean isValidLotSize() {
        if (quantity == null) return true;
        return quantity % 100 == 0;
    }
}
