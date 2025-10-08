package com.bookstore.entity;

import jakarta.persistence.*;
import lombok.*;
import java.sql.Timestamp;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "PhieuKiemKho")
public class PhieuKiemKhoEntity extends BaseEntity {

    @Column(name = "MaPKK", unique = true, nullable = false)
    private String maPKK;

    @Column(name = "NgayKiem")
    private Timestamp ngayKiem;

    @Column(name = "MoTa")
    private String moTa;

    @ManyToOne
    @JoinColumn(name = "MaNV")
    private NhanVienEntity nhanVien;

    @Column(name = "TrangThai")
    private Boolean trangThai = true;
}
