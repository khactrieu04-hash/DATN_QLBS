package com.bookstore.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "LoaiSanPham")
public class LoaiSanPhamEntity extends BaseEntity {

    @Column(name = "MaLSP", unique = true)
    private String maLSP;

    @Column(name = "TenLoai")
    private String tenLoai;

    @Column(name = "MoTa")
    private String moTa;

    @JsonIgnore
    @OneToMany(mappedBy = "loaiSanPham", fetch = FetchType.LAZY)
    private List<SanPhamEntity> sanPhams;
}
