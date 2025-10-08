package com.bookstore.entity;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "GioHang")
public class GioHangEntity extends BaseEntity {

    @Column(name = "SoLuong")
    private Integer soLuong;

    @Column(name = "GiaBan")
    private BigDecimal giaBan;

    @Column(name = "TongTien")
    private BigDecimal tongTien;

    @ManyToOne
    @JoinColumn(name = "MaSP")
    private SanPhamEntity sanPham;

    @ManyToOne
    @JoinColumn(name = "MaKH")
    private KhachHangEntity khachHang;
}
