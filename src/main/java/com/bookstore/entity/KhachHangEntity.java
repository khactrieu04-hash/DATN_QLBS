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
@Table(name = "KhachHang")
public class KhachHangEntity extends BaseEntity {

    @Column(name = "MaKH", unique = true)
    private String maKH;

    @Column(name = "HoTenKH")
    private String hoTenKH;

    @Column(name = "Email")
    private String email;

    @Column(name = "TichDiem")
    private BigDecimal tichDiem;

    @Column(name = "SDT")
    private String sdt;

    @Column(name = "DiaChi")
    private String diaChi;

    @Column(name = "TrangThai")
    private Boolean trangThai;

    @ManyToOne
    @JoinColumn(name = "MaLKH")
    private LoaiKhachHangEntity loaiKhachHang;

    @ManyToOne
    @JoinColumn(name = "MaTK")
    private TaiKhoanEntity taiKhoan;

    @JsonIgnore
    @OneToMany(mappedBy = "khachHang", fetch = FetchType.LAZY)
    private List<HoaDonEntity> hoaDons;

    @JsonIgnore
    @OneToMany(mappedBy = "khachHang", fetch = FetchType.LAZY)
    private List<GioHangEntity> gioHangs;

    @JsonIgnore
    @OneToMany(mappedBy = "khachHang", fetch = FetchType.LAZY)
    private List<YeuThichEntity> yeuThiches;
}
