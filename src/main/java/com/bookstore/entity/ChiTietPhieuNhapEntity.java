package com.bookstore.entity;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "ChiTietPhieuNhap")
public class ChiTietPhieuNhapEntity extends BaseEntity {

    @Column(name = "MaCTPN", unique = true)
    private String maCTPN;

    @Column(name = "SoLuong")
    private Integer soLuong;

    @Column(name = "GiaNhap")
    private BigDecimal giaNhap;

    @Column(name = "TongTien")
    private BigDecimal tongTien;

    @ManyToOne
    @JoinColumn(name = "MaSP")
    private SanPhamEntity sanPham;

    @ManyToOne
    @JoinColumn(name = "MaPN")
    private PhieuNhapEntity phieuNhap;

    @JsonIgnore
    @OneToMany(mappedBy = "chiTietPhieuNhap", fetch = FetchType.LAZY)
    private List<LichSuGiaEntity> lichSuGias;

    @JsonIgnore
    @OneToMany(mappedBy = "chiTietPhieuNhap", fetch = FetchType.LAZY)
    private List<KhoEntity> khos;

    @JsonIgnore
    @OneToMany(mappedBy = "chiTietPhieuNhap", fetch = FetchType.LAZY)
    private List<ChiTietHoaDonEntity> chiTietHoaDons;
}
