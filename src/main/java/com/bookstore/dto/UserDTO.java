package com.bookstore.dto;

import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class UserDTO extends BaseDTO {
    private String username;
    private String password;  // nếu chỉ dùng để đăng ký/login, bạn có thể bỏ khi trả API
    private String fullName;
    private String email;
    private String phone;
    private Set<String> roleNames; // lấy từ RoleEntity
}
