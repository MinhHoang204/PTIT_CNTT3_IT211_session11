package main.bai4.service;

import com.example.promotion.dto.ApplyPromotionRequest;
import com.example.promotion.dto.CreatePromotionRequest;
import com.example.promotion.entity.Order;
import com.example.promotion.entity.Promotion;

public interface PromotionService {
    Promotion createPromotion(
            CreatePromotionRequest request
    );

    Order applyPromotion(
            ApplyPromotionRequest request
    );
}
