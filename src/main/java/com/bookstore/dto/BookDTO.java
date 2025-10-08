package com.bookstore.dto;

import lombok.*;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class BookDTO extends BaseDTO {
    private String title;
    private String author;
    private Double price;
    private Integer stock;
    private String isbn;

    private Long categoryId;
    private String categoryName;

    private Long supplierId;
    private String supplierName;
}
