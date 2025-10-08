package com.bookstore.entity;

import jakarta.persistence.*;
import lombok.*;
import java.sql.Timestamp;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "SanPham")
public class SanPhamEntity extends BaseEntity {

    @Column(name = "MaSP", unique = true)
    private String maSP;

    @Column(name = "TenSP")
    private String tenSP;

    @Column(name = "MoTa")
    private String moTa;

    @Column(name = "HinhAnh")
    private String hinhAnh;

    @Column(name = "TrangThai")
    private Boolean trangThai;

    @ManyToOne
    @JoinColumn(name = "MaLSP")
    private LoaiSanPhamEntity loaiSanPham;

    @ManyToOne
    @JoinColumn(name = "MaKM")
    private KhuyenMaiEntity khuyenMai;

    @JsonIgnore
    @OneToMany(mappedBy = "sanPham", fetch = FetchType.LAZY)
    private List<ChiTietHoaDonEntity> chiTietHoaDons;

    @JsonIgnore
    @OneToMany(mappedBy = "sanPham", fetch = FetchType.LAZY)
    private List<ChiTietPhieuNhapEntity> chiTietPhieuNhaps;

    @JsonIgnore
    @OneToMany(mappedBy = "sanPham", fetch = FetchType.LAZY)
    private List<KhoEntity> khos;

    @JsonIgnore
    @OneToMany(mappedBy = "sanPham", fetch = FetchType.LAZY)
    private List<LichSuGiaEntity> lichSuGias;

    @JsonIgnore
    @OneToMany(mappedBy = "sanPham", fetch = FetchType.LAZY)
    private List<GioHangEntity> gioHangs;

    @JsonIgnore
    @OneToMany(mappedBy = "sanPham", fetch = FetchType.LAZY)
    private List<YeuThichEntity> yeuThiches;

    @JsonIgnore
    @OneToMany(mappedBy = "sanPham", fetch = FetchType.LAZY)
    private List<ChiTietPhieuDeXuatNhapEntity> chiTietPhieuDeXuatNhaps;
}
