package com.re.bai05.service;

import com.re.bai05.dto.OrderRequest;
import com.re.bai05.exception.MarginViolationException;
import com.re.bai05.model.StockOrder;
import com.re.bai05.repository.StockOrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PlaceOrderService {

    private final StockOrderRepository stockOrderRepository;

    private static final double DEFAULT_REFERENCE_PRICE = 100.0;
    private static final double MAX_MARGIN_PERCENTAGE = 0.07;

    public StockOrder placeOrder(OrderRequest request, String username) {
        // Logic lõi (Core Business): kiểm tra Margin
        double allowedMargin = DEFAULT_REFERENCE_PRICE * MAX_MARGIN_PERCENTAGE;
        double minPrice = DEFAULT_REFERENCE_PRICE - allowedMargin;
        double maxPrice = DEFAULT_REFERENCE_PRICE + allowedMargin;

        if (request.getPrice() < minPrice || request.getPrice() > maxPrice) {
            throw new MarginViolationException("Mức giá đặt lệnh lệch quá 7% so với giá tham chiếu (100.0)");
        }

        // Lưu lệnh vào CSDL
        StockOrder stockOrder = new StockOrder();
        stockOrder.setStockCode(request.getStockCode());
        stockOrder.setQuantity(request.getQuantity());
        stockOrder.setPrice(request.getPrice());
        stockOrder.setOrderType(request.getOrderType());

        return stockOrderRepository.save(stockOrder);
    }
}
