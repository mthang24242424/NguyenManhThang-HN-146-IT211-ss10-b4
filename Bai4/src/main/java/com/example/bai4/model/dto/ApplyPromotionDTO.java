package com.example.bai4.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class ApplyPromotionDTO {
    @NotNull(message = "order id can not null")
    private Long orderId;
    @NotBlank(message = "promo code can not blank")
    private String promoCode;
}
