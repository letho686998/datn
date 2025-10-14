package com.ethsoft.mydatn.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.List;


@Entity
@Table(name = "san_pham_chi_tiet")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SanPhamChiTietEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "ma_spct", length = 50, unique = true)
    private String maSPCT;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "san_pham_id")
    private SanPhamEntity sanPham;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "mau_sac_id")
    private MauSacEntity mauSac;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "kich_co_id")
    private KichCoEntity kichCo;

    @OneToMany(mappedBy = "sanPhamChiTiet", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<SanPhamHinhAnhEntity> hinhAnhs;


    private Integer trangThai;
    private Integer soLuongTon;

    @Column(precision = 18, scale = 2)
    private BigDecimal donGia;

    @Column(columnDefinition = "nvarchar(255)")
    private String moTa;

    private String nguoiTao;
    private String nguoiCapNhat;
    private LocalDateTime ngayTao;
    private LocalDateTime ngayCapNhat;
}
