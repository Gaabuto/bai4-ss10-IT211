package com.example.bai4.model.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ApplyPromoRequest {

    private Long orderId;

    private String promoCode;
}