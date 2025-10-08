package com.bookstore.entity;

import jakarta.persistence.*;
import lombok.*;
import java.sql.Timestamp;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "BinhLuan")
public class BinhLuanEntity extends BaseEntity {

    @Column(name = "MaBL", unique = true)
    private String maBL;

    @Column(name = "NoiDung")
    private String noiDung;

    @Column(name = "DiemSo")
    private String diemSo;

    @Column(name = "TrangThai")
    private Boolean trangThai;

    @ManyToOne
    @JoinColumn(name = "MaCTHD")
    private ChiTietHoaDonEntity chiTietHoaDon;
}
