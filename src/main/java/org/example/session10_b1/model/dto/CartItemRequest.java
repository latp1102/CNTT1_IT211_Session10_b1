package org.example.session10_b1.model.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CartItemRequest {
    @NotBlank(message = "userId ko để trống")
    private String userId;
    @NotBlank(message = "productId ko để trống")
    private String productId;
    @NotNull(message = "quantity ko để trống")
    @Min(value = 1, message = "quantity phải lớn hơn 0")
    private Integer quantity;
}
