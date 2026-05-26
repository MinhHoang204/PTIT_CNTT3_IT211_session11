package main.bai2.service.impl;

import com.example.payment.dto.CreateOrderRequest;
import com.example.payment.entity.Order;
import com.example.payment.entity.User;
import com.example.payment.repository.OrderRepository;
import com.example.payment.repository.UserRepository;
import com.example.payment.service.OrderService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderServiceImpl implements OrderService {
    private final UserRepository userRepository;
    private final OrderRepository orderRepository;

    @Override
    public Order createOrder(CreateOrderRequest request) {

        log.info(
                "Tạo order mới: userId={}, totalAmount={}",
                request.getUserId(),
                request.getTotalAmount()
        );

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> {
                    log.warn(
                            "Không tìm thấy user để tạo order: userId={}",
                            request.getUserId()
                    );

                    return new RuntimeException("User không tồn tại");
                });

        Order order = Order.builder()
                .user(user)
                .totalAmount(request.getTotalAmount())
                .status("PENDING")
                .build();

        log.info(
                "Order được tạo thành công: userId={}, status=PENDING",
                user.getId()
        );

        return orderRepository.save(order);
    }
}