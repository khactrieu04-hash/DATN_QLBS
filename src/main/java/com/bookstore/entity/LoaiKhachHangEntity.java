package com.bookstore.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "LoaiKhachHang")
public class LoaiKhachHangEntity extends BaseEntity {

    @Column(name = "MaLKH", unique = true)
    private String maLKH;

    @Column(name = "TenLoaiKH")
    private String tenLoaiKH;

    @Column(name = "MoTa")
    private String moTa;

    @ManyToOne
    @JoinColumn(name = "MaKM")
    private KhuyenMaiEntity khuyenMai;

    @JsonIgnore
    @OneToMany(mappedBy = "loaiKhachHang", fetch = FetchType.LAZY)
    private List<KhachHangEntity> khachHangs;
}
