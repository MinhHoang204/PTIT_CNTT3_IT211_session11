package main.bai2.controller;

import com.example.payment.dto.PaymentRequest;
import com.example.payment.service.PaymentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payment")
@RequiredArgsConstructor
@Slf4j
public class PaymentController {
    private final PaymentService paymentService;

    @PostMapping("/pay")
    public String pay(
            @Valid @RequestBody PaymentRequest request
    ) {

        log.info(
                "API thanh toán được gọi: orderId={}, userId={}",
                request.getOrderId(),
                request.getUserId()
        );

        paymentService.pay(request);

        return "Thanh toán thành công";
    }
}