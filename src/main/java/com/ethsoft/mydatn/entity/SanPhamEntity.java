package com.ethsoft.mydatn.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "san_pham",
        uniqueConstraints = @UniqueConstraint(columnNames = "ma_san_pham"))
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SanPhamEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "ma_san_pham", nullable = false, unique = true, length = 20)
    private String maSanPham;

    @Column(name = "ten_san_pham", nullable = false, length = 255)
    private String tenSanPham;

    @Column(name = "trang_thai")
    private Integer trangThai;

    @Column(name = "ngay_tao")
    private LocalDateTime ngayTao;

    // ================== QUAN HỆ ==================
    @ManyToOne
    @JoinColumn(name = "thuong_hieu_id")
    private ThuongHieuEntity thuongHieu;

    @ManyToOne
    @JoinColumn(name = "danh_muc_id")
    private DanhMucEntity danhMuc;

    @ManyToOne
    @JoinColumn(name = "chat_lieu_de_id")
    private ChatLieuDeEntity chatLieuDe;

    @ManyToOne
    @JoinColumn(name = "chat_lieu_vai_id")
    private ChatLieuVaiEntity chatLieuVai;

    @ManyToOne
    @JoinColumn(name = "xuat_xu_id")
    private XuatXuEntity xuatXu;

    @OneToMany(mappedBy = "sanPham", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<SanPhamChiTietEntity> chiTietList;

}
