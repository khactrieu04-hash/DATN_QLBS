package com.bookstore.entity;

import jakarta.persistence.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "ChiTietPhieuDeXuatNhap")
public class ChiTietPhieuDeXuatNhapEntity extends BaseEntity {

    @Column(name = "MaCTDXPN", unique = true)
    private String maCTDXPN;

    @Column(name = "SoLuong")
    private Integer soLuong;

    @Column(name = "GiaNhap")
    private Integer giaNhap;

    @Column(name = "TongTien")
    private Integer tongTien;

    @ManyToOne
    @JoinColumn(name = "MaSP")
    private SanPhamEntity sanPham;

    @ManyToOne
    @JoinColumn(name = "MaDXPN")
    private PhieuDeXuatNhapEntity phieuDeXuatNhap;
}
