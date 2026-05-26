package main.bai4.service;

import com.example.promotion.dto.ApplyPromotionRequest;
import com.example.promotion.dto.CreatePromotionRequest;
import com.example.promotion.entity.Order;
import com.example.promotion.entity.Promotion;
import com.example.promotion.exception.BusinessException;
import com.example.promotion.repository.OrderRepository;
import com.example.promotion.repository.PromotionRepository;
import com.example.promotion.service.PromotionService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class PromotionServiceImpl implements PromotionService {
    private final PromotionRepository promotionRepository;
    private final OrderRepository orderRepository;

    @Override
    public Promotion createPromotion(
            CreatePromotionRequest request
    ) {

        log.debug(
                "Tạo promotion mới: code={}, discount={}, active={}",
                request.getCode(),
                request.getDiscountPercent(),
                request.getIsActive()
        );

        Promotion promotion = Promotion.builder()
                .code(request.getCode())
                .discountPercent(request.getDiscountPercent())
                .isActive(request.getIsActive())
                .build();

        Promotion saved =
                promotionRepository.save(promotion);

        log.info(
                "Tạo promotion thành công: code={}",
                saved.getCode()
        );

        return saved;
    }

    @Override
    public Order applyPromotion(
            ApplyPromotionRequest request
    ) {

        log.debug(
                "Áp dụng mã giảm giá: orderId={}, promoCode={}",
                request.getOrderId(),
                request.getPromoCode()
        );

        if ("EXPIRED".equals(request.getPromoCode())) {

            throw new BusinessException(
                    "PROMO_INVALID",
                    "Mã giảm giá đã hết hạn hoặc bị vô hiệu hóa"
            );
        }

        if ("CRASH".equals(request.getPromoCode())) {

            throw new NullPointerException(
                    "Mô phỏng lỗi hệ thống"
            );
        }

        Promotion promotion =
                promotionRepository.findByCode(
                                request.getPromoCode()
                        )
                        .orElseThrow(() ->
                                new BusinessException(
                                        "PROMO_INVALID",
                                        "Mã giảm giá không tồn tại"
                                )
                        );

        if (!promotion.getIsActive()) {

            throw new BusinessException(
                    "PROMO_INVALID",
                    "Mã giảm giá đã bị vô hiệu hóa"
            );
        }

        Order order = orderRepository
                .findById(request.getOrderId())
                .orElseThrow(() ->
                        new BusinessException(
                                "ORDER_NOT_FOUND",
                                "Không tìm thấy đơn hàng"
                        )
                );

        double discountAmount =
                order.getTotalAmount()
                        * promotion.getDiscountPercent()
                        / 100.0;

        double finalAmount =
                order.getTotalAmount() - discountAmount;

        order.setDiscountAmount(discountAmount);
        order.setFinalAmount(finalAmount);
        Order saved = orderRepository.save(order);
        log.info(
                "Áp dụng promotion thành công: orderId={}, promoCode={}, finalAmount={}",
                saved.getId(),
                promotion.getCode(),
                saved.getFinalAmount()
        );

        return saved;
    }
}