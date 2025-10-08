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
@Table(name = "PhieuDeXuatNhap")
public class PhieuDeXuatNhapEntity extends BaseEntity {

    @Column(name = "MaDXPN", unique = true)
    private String maDXPN;

    @Column(name = "MoTa")
    private String moTa;

    @Column(name = "TongTien")
    private BigDecimal tongTien;

    @Column(name = "TrangThai")
    private Boolean trangThai;

    @ManyToOne
    @JoinColumn(name = "MaNV")
    private NhanVienEntity nhanVien;

    @JsonIgnore
    @OneToMany(mappedBy = "phieuDeXuatNhap", fetch = FetchType.LAZY)
    private List<ChiTietPhieuDeXuatNhapEntity> chiTietPhieuDeXuatNhaps;

    @JsonIgnore
    @OneToMany(mappedBy = "phieuDeXuatNhap", fetch = FetchType.LAZY)
    private List<PhieuNhapEntity> phieuNhaps;
}
	