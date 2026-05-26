package main.bai4.controller;

import com.example.promotion.dto.ApplyPromotionRequest;
import com.example.promotion.dto.CreatePromotionRequest;
import com.example.promotion.entity.Order;
import com.example.promotion.entity.Promotion;
import com.example.promotion.service.PromotionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/promo")
@RequiredArgsConstructor
public class PromotionController {
    private final PromotionService promotionService;

    @PostMapping
    public Promotion createPromotion(
            @Valid @RequestBody
            CreatePromotionRequest request
    ) {

        return promotionService.createPromotion(request);
    }

    @PostMapping("/apply")
    public Order applyPromotion(
            @Valid @RequestBody
            ApplyPromotionRequest request
    ) {

        return promotionService.applyPromotion(request);
    }
}