package main.bai2.service;

import com.example.payment.dto.CreateOrderRequest;
import com.example.payment.entity.Order;

public interface OrderService {
    Order createOrder(CreateOrderRequest request);
}