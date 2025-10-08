package com.bookstore.entity;

import jakarta.persistence.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "YeuThich")
public class YeuThichEntity extends BaseEntity {

    @ManyToOne
    @JoinColumn(name = "MaSP")
    private SanPhamEntity sanPham;

    @ManyToOne
    @JoinColumn(name = "MaKH")
    private KhachHangEntity khachHang;
}
