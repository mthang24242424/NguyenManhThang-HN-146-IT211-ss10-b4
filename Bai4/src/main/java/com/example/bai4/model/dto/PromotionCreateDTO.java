package com.example.bai4.model.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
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
public class PromotionCreateDTO {
    @NotBlank(message = "code can not blank")
    private String code;
    @NotNull(message = "discount percent can not null")
    @Min(value = 1, message = "discount percent must be greater than or equal to 1")
    @Max(value = 100, message = "discount percent must be less than or equal to 100")
    private Integer discountPercent;
    @NotNull(message = "active status can not null")
    private Boolean isActive;
}
