package org.example.session10_b2.model.dto;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class CreateAccountRequest {
    private Long userId;
    private Double balance;
}
