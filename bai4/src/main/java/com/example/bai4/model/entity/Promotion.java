package com.example.bai4.model.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Promotion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Code khong duoc de trong")
    private String code;

    @Min(value = 1, message = "discountPercent phai >= 1")
    @Max(value = 100, message = "discountPercent phai <= 100")
    private Integer discountPercent;

    private Boolean isActive;
}