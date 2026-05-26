package main.bai2.controller;

import com.example.payment.dto.CreateOrderRequest;
import com.example.payment.entity.Order;
import com.example.payment.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {
    private final OrderService orderService;

    @PostMapping
    public Order create(
            @Valid @RequestBody CreateOrderRequest request
    ) {

        return orderService.createOrder(request);
    }
}