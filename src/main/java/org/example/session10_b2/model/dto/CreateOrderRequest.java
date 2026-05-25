package org.example.session10_b2.model.dto;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class CreateOrderRequest {
    private Long userId;
    private Double totalAmount;
}
