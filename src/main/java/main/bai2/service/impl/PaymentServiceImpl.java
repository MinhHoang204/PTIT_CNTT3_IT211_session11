package main.bai2.service.impl;

import com.example.payment.dto.PaymentRequest;
import com.example.payment.entity.Order;
import com.example.payment.entity.UserAccount;
import com.example.payment.repository.OrderRepository;
import com.example.payment.repository.UserAccountRepository;
import com.example.payment.service.PaymentService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class PaymentServiceImpl implements PaymentService {
    private final OrderRepository orderRepository;
    private final UserAccountRepository accountRepository;

    @Override
    @Transactional
    public void pay(PaymentRequest request) {

        try {

            log.info(
                    "Bắt đầu thanh toán: orderId={}, userId={}, amount={}",
                    request.getOrderId(),
                    request.getUserId(),
                    request.getAmount()
            );

            Order order = orderRepository.findById(request.getOrderId())
                    .orElseThrow(() -> {
                        log.warn(
                                "Không tìm thấy order: orderId={}",
                                request.getOrderId()
                        );

                        return new RuntimeException("Order không tồn tại");
                    });

            if (!order.getUser().getId().equals(request.getUserId())) {

                log.warn(
                        "User không sở hữu order: orderId={}, requestUserId={}, ownerId={}",
                        order.getId(),
                        request.getUserId(),
                        order.getUser().getId()
                );

                throw new RuntimeException(
                        "Không thể thanh toán order của người khác"
                );
            }

            if ("PAID".equals(order.getStatus())) {

                log.warn(
                        "Order đã được thanh toán trước đó: orderId={}",
                        order.getId()
                );

                throw new RuntimeException("Order đã PAID");
            }

            UserAccount account = accountRepository
                    .findByUserId(request.getUserId())
                    .orElseThrow(() -> {
                        log.warn(
                                "Không tìm thấy tài khoản: userId={}",
                                request.getUserId()
                        );

                        return new RuntimeException("Account không tồn tại");
                    });

            if (account.getBalance() < request.getAmount()) {

                log.warn(
                        "Số dư không đủ: userId={}, balance={}, paymentAmount={}",
                        request.getUserId(),
                        account.getBalance(),
                        request.getAmount()
                );

                throw new RuntimeException("Không đủ số dư");
            }

            if (request.getAmount() == 9999D) {
                throw new RuntimeException("Đứt kết nối DB");
            }

            account.setBalance(
                    account.getBalance() - request.getAmount()
            );

            order.setStatus("PAID");

            accountRepository.save(account);
            orderRepository.save(order);

            log.info(
                    "Thanh toán thành công: orderId={}, userId={}, remainBalance={}, status={}",
                    order.getId(),
                    request.getUserId(),
                    account.getBalance(),
                    order.getStatus()
            );

        } catch (RuntimeException e) {

            log.error(
                    "Lỗi hệ thống khi thanh toán: orderId={}, userId={}, message={}",
                    request.getOrderId(),
                    request.getUserId(),
                    e.getMessage(),
                    e
            );

            throw e;
        }
    }
}