package com.bookstore.dto;

import lombok.*;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class SupplierDTO extends BaseDTO {
    private String name;
    private String contact;
    private String address;
}
