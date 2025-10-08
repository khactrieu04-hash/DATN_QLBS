package com.bookstore.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "LoaiKhuyenMai")
public class LoaiKhuyenMaiEntity extends BaseEntity {

    @Column(name = "MaLKM", unique = true)
    private String maLKM;

    @Column(name = "TenLoaiKM")
    private String tenLoaiKM;

    @Column(name = "MoTa")
    private String moTa;

    @JsonIgnore
    @OneToMany(mappedBy = "loaiKhuyenMai", fetch = FetchType.LAZY)
    private List<KhuyenMaiEntity> khuyenMais;
}
