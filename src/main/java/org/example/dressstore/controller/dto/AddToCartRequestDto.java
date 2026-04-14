package org.example.dressstore.controller.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class AddToCartRequestDto {
    private Integer userId;
    private Integer productId;
    private Integer quantity;
}
