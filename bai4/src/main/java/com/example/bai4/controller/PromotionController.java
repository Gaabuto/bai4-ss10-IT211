package com.example.bai4.controller;


import com.example.bai4.model.dto.ApplyPromoRequest;
import com.example.bai4.model.entity.Order;
import com.example.bai4.model.entity.Promotion;
import com.example.bai4.service.PromotionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/promo")
@RequiredArgsConstructor
public class PromotionController {

    private final PromotionService promotionService;

    @PostMapping
    public Promotion createPromotion(
            @Valid @RequestBody Promotion promotion
    ) {
        return promotionService.createPromotion(promotion);
    }

    @PostMapping("/apply")
    public Order applyPromo(
            @RequestBody ApplyPromoRequest request
    ) {
        return promotionService.applyPromo(request);
    }
}