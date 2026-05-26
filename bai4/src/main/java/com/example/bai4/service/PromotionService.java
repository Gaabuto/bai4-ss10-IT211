package com.example.bai4.service;

import com.example.bai4.exception.BusinessException;
import com.example.bai4.model.dto.ApplyPromoRequest;
import com.example.bai4.model.entity.Order;
import com.example.bai4.model.entity.Promotion;
import com.example.bai4.repository.OrderRepository;
import com.example.bai4.repository.PromotionRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class PromotionService {

    private final PromotionRepository promotionRepository;

    private final OrderRepository orderRepository;

    public Promotion createPromotion(Promotion promotion) {
        return promotionRepository.save(promotion);
    }

    public Order applyPromo(ApplyPromoRequest request) {

        if (request.getPromoCode().equals("EXPIRED")) {
            throw new BusinessException(
                    "PROMO_INVALID",
                    "Ma giam gia da het han"
            );
        }

        if (request.getPromoCode().equals("CRASH")) {
            throw new NullPointerException("Gia lap loi he thong");
        }

        Promotion promotion = promotionRepository
                .findByCode(request.getPromoCode())
                .orElseThrow(() ->
                        new BusinessException(
                                "PROMO_INVALID",
                                "Ma giam gia khong ton tai"
                        )
                );

        if (!promotion.getIsActive()) {
            throw new BusinessException(
                    "PROMO_INVALID",
                    "Ma giam gia da bi vo hieu hoa"
            );
        }

        Order order = orderRepository
                .findById(request.getOrderId())
                .orElseThrow(() ->
                        new BusinessException(
                                "ORDER_NOT_FOUND",
                                "Khong tim thay don hang"
                        )
                );

        Double discountAmount =
                order.getTotalAmount()
                        * promotion.getDiscountPercent()
                        / 100;

        Double finalAmount =
                order.getTotalAmount() - discountAmount;

        order.setDiscountAmount(discountAmount);

        order.setFinalAmount(finalAmount);

        return orderRepository.save(order);
    }
}