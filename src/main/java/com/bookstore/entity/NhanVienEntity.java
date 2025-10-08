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
@Table(name = "NhanVien")
public class NhanVienEntity extends BaseEntity {

    @Column(name = "MaNV", unique = true)
    private String maNV;

    @Column(name = "HoTenNV")
    private String hoTenNV;

    @Column(name = "NgaySinh")
    private Timestamp ngaySinh;

    @Column(name = "GioiTinh")
    private Boolean gioiTinh;

    @Column(name = "SDT")
    private String sdt;

    @Column(name = "Email")
    private String email;

    @Column(name = "TrangThai")
    private Boolean trangThai;

    @ManyToOne
    @JoinColumn(name = "MaTK")
    private TaiKhoanEntity taiKhoan;

    @JsonIgnore
    @OneToMany(mappedBy = "nhanVien", fetch = FetchType.LAZY)
    private List<HoaDonEntity> hoaDons;

    @JsonIgnore
    @OneToMany(mappedBy = "nhanVien", fetch = FetchType.LAZY)
    private List<PhieuNhapEntity> phieuNhaps;

    @JsonIgnore
    @OneToMany(mappedBy = "nhanVien", fetch = FetchType.LAZY)
    private List<PhieuDeXuatNhapEntity> phieuDeXuatNhaps;
}
