package com.bookstore.dto;

import lombok.*;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class InventoryDTO extends BaseDTO {
    private String productType; // BOOK or STATIONERY
    private Long productId;
    private Integer quantity;
}
