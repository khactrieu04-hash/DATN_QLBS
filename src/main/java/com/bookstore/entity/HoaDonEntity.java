package com.bookstore.entity;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnore;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "HoaDon")

public class HoaDonEntity extends BaseEntity {

	@Column(name = "MaHD", unique = true)
    private String maHD;

    @Column(name = "LoaiHD")
    private Boolean loaiHD;

    @Column(name = "PhuongThucThanhToan")
    private Boolean phuongThucThanhToan;

    @Column(name = "TrangThai")
    private String trangThai;

    @Column(name = "ChietKhau")
    private BigDecimal chietKhau;

    @Column(name = "TongTien")
    private BigDecimal tongTien;

    @Column(name = "TongTienSauKM")
    private BigDecimal tongTienSauKM;

    @ManyToOne
    @JoinColumn(name = "MaKH")
    private KhachHangEntity khachHang;

    @ManyToOne
    @JoinColumn(name = "MaNV")
    private NhanVienEntity nhanVien;

    @ManyToOne
    @JoinColumn(name = "MaKM")
    private KhuyenMaiEntity khuyenMai;

    @JsonIgnore
    @OneToMany(mappedBy = "hoaDon", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<ChiTietHoaDonEntity> chiTietHoaDons;

    @JsonIgnore
    @OneToMany(mappedBy = "hoaDon", fetch = FetchType.LAZY)
    private List<PhieuDoiTraEntity> phieuDoiTras;
}
