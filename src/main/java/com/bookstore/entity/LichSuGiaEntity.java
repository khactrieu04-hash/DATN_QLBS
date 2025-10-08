package com.bookstore.entity;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.sql.Timestamp;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "LichSuGia")
public class LichSuGiaEntity extends BaseEntity {

    @Column(name = "MaLSG", unique = true)
    private String maLSG;

    @Column(name = "GiaBan")
    private BigDecimal giaBan;

    @Column(name = "TrangThai")
    private Boolean trangThai;

    @Column(name = "NgayKetThuc")
    private Timestamp ngayKetThuc;

    @ManyToOne
    @JoinColumn(name = "MaSP")
    private SanPhamEntity sanPham;

    @ManyToOne
    @JoinColumn(name = "MaCTPN")
    private ChiTietPhieuNhapEntity chiTietPhieuNhap;
}
	