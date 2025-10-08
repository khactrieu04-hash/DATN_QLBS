package com.bookstore.dto;

import lombok.*;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class StationeryDTO extends BaseDTO {
    private String name;
    private String brand;
    private Double price;
    private Integer stock;

    private Long categoryId;
    private Long supplierId;
}
