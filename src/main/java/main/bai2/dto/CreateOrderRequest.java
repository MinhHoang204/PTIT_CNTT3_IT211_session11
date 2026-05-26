package main.bai2.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CreateOrderRequest {
    @NotNull(message = "userId không được null")
    private Long userId;

    @NotNull(message = "totalAmount không được null")
    @Min(value = 1, message = "totalAmount phải > 0")
    private Double totalAmount;
}