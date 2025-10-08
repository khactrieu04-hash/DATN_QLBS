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
@Table(name = "KhuyenMai")
public class KhuyenMaiEntity extends BaseEntity {

    @Column(name = "MaKM", unique = true)
    private String maKM;

    @Column(name = "TenKM")
    private String tenKM;

    @Column(name = "GiaTri")
    private BigDecimal giaTri;

    @Column(name = "TrangThai")
    private Boolean trangThai;

    @Column(name = "NgayKetThuc")
    private Timestamp ngayKetThuc;

    @ManyToOne
    @JoinColumn(name = "MaLKM")
    private LoaiKhuyenMaiEntity loaiKhuyenMai;

    @JsonIgnore
    @OneToMany(mappedBy = "khuyenMai", fetch = FetchType.LAZY)
    private List<SanPhamEntity> sanPhams;

    @JsonIgnore
    @OneToMany(mappedBy = "khuyenMai", fetch = FetchType.LAZY)
    private List<HoaDonEntity> hoaDons;

    @JsonIgnore
    @OneToMany(mappedBy = "khuyenMai", fetch = FetchType.LAZY)
    private List<LoaiKhachHangEntity> loaiKhachHangs;
}
