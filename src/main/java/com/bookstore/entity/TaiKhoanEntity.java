package com.bookstore.entity;

import jakarta.persistence.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "TaiKhoan")
public class TaiKhoanEntity extends BaseEntity {

    @Column(name = "MaTK", unique = true, nullable = false)
    private String maTK;

    @Column(name = "TenDangNhap", unique = true, nullable = false)
    private String tenDangNhap;

    @Column(name = "MatKhau", nullable = false)
    private String matKhau;

    @Enumerated(EnumType.STRING)
    @Column(name = "VaiTro", nullable = false)
    private Role vaiTro;

    @Column(name = "TrangThai")
    private Boolean trangThai = true; 
}
