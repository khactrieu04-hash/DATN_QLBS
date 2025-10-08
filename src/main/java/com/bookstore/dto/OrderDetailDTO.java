package com.bookstore.dto;

import lombok.*;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class OrderDetailDTO extends BaseDTO {
    private Long orderId;        
    private String productType;  
    private Long productId;
    private Integer quantity;
    private Double price;
}
