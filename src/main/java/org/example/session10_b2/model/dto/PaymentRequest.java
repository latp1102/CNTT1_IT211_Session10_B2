package org.example.session10_b2.model.dto;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class PaymentRequest {
    private Long orderId;
    private String userId;
    private Double amount;
}
