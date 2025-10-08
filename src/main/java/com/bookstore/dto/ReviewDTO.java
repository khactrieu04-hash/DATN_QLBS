package com.bookstore.dto;

import lombok.*;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class ReviewDTO extends BaseDTO {
    private String comment;
    private Integer rating;       // 1–5 stars
    private String productType;   // BOOK or STATIONERY
    private Long productId;
    private Long customerId;      // lấy id của CustomerEntity
}
