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
@Table(name = "ChiTietHoaDon")
public class ChiTietHoaDonEntity extends BaseEntity {

	@Column(name = "MaCTHD", unique = true)
	private String maCTHD;

	@Column(name = "SoLuong")
	private Integer soLuong;

	@Column(name = "GiaBan")
	private BigDecimal giaBan;

	@Column(name = "TongTien")
	private BigDecimal tongTien;

	@ManyToOne(cascade = { CascadeType.PERSIST, CascadeType.MERGE })
	@JoinColumn(name = "MaHD")
	private HoaDonEntity hoaDon;

	@ManyToOne
	@JoinColumn(name = "MaSP")
	private SanPhamEntity sanPham;

	@ManyToOne
	@JoinColumn(name = "MaCTPN")
	private ChiTietPhieuNhapEntity chiTietPhieuNhap;

	@JsonIgnore
	@OneToMany(mappedBy = "chiTietHoaDon", fetch = FetchType.LAZY)
	private List<BinhLuanEntity> binhLuans;
}
