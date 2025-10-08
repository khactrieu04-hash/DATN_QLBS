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
@Table(name = "PhieuNhap")
public class PhieuNhapEntity extends BaseEntity {

    @Column(name = "MaPN", unique = true)
    private String maPN;

    @Column(name = "ChietKhau")
    private BigDecimal chietKhau;

    @Column(name = "TongTien")
    private BigDecimal tongTien;

    @Column(name = "MoTa")
    private String moTa;

    @ManyToOne
    @JoinColumn(name = "MaNV")
    private NhanVienEntity nhanVien;

    @ManyToOne
    @JoinColumn(name = "MaDXPN")
    private PhieuDeXuatNhapEntity phieuDeXuatNhap;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "MaNCC")
    private NhaCungCapEntity nhaCungCap;

    @JsonIgnore
    @OneToMany(mappedBy = "phieuNhap", fetch = FetchType.LAZY)
    private List<ChiTietPhieuNhapEntity> chiTietPhieuNhaps;
}
