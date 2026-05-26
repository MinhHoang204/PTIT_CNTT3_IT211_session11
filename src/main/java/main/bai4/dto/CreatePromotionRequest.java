package main.bai4.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CreatePromotionRequest {
    @NotBlank(message = "Code không được để trống")
    private String code;

    @NotNull(message = "discountPercent không được null")
    @Min(value = 1, message = "discountPercent phải >= 1")
    @Max(value = 100, message = "discountPercent phải <= 100")
    private Integer discountPercent;

    @NotNull(message = "isActive không được null")
    private Boolean isActive;
}