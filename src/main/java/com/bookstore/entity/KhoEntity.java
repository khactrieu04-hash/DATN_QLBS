package com.bookstore.entity;

import jakarta.persistence.*;
import lombok.*;
import java.sql.Timestamp;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "Kho")
public class KhoEntity extends BaseEntity {

    @Column(name = "MaKho", unique = true)
    private String maKho;

    @Column(name = "SoLuongTon")
    private Integer soLuongTon;

    @Column(name = "TrangThai")
    private Boolean trangThai;

    @ManyToOne
    @JoinColumn(name = "MaSP")
    private SanPhamEntity sanPham;

    @ManyToOne
    @JoinColumn(name = "MaCTPN")
    private ChiTietPhieuNhapEntity chiTietPhieuNhap;

    @Column(name = "NgayCapNhat")
    private Timestamp ngayCapNhat;
}
	