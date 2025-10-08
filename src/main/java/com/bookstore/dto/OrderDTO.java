package com.bookstore.dto;

import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class OrderDTO extends BaseDTO {
    private Long customerId;          // tham chiếu tới CustomerEntity
    private Double totalPrice;
    private String status;            // NEW, PAID, SHIPPED
    private List<OrderDetailDTO> orderDetails; // danh sách chi tiết đơn hàng
}
