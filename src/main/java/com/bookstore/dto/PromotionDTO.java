package com.bookstore.dto;

import lombok.*;
import lombok.experimental.SuperBuilder;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class PromotionDTO extends BaseDTO {
    private String name;
    private Double discountPercent;
    private LocalDate startDate;
    private LocalDate endDate;
}
