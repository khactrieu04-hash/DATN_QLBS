package com.bookstore.entity;

import jakarta.persistence.*;
import lombok.*;
import java.sql.Timestamp;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "PhieuDoiTra")
public class PhieuDoiTraEntity extends BaseEntity {

    @Column(name = "MaPDT", unique = true)
    private String maPDT;

    @Column(name = "LyDo")
    private String lyDo;

    @Column(name = "TrangThai")
    private Boolean trangThai;

    @ManyToOne(cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinColumn(name = "MaHD")
    private HoaDonEntity hoaDon;

}
