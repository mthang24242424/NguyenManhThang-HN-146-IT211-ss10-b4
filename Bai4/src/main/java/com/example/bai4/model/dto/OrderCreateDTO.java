package com.example.bai4.model.dto;

import jakarta.validation.constraints.DecimalMin;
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
public class OrderCreateDTO {
    @NotNull(message = "total amount can not null")
    @DecimalMin(value = "0.01", message = "total amount must be greater than 0")
    private Double totalAmount;
}
