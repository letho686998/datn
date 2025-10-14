package com.ethsoft.mydatn.entity;

import jakarta.persistence.*;
import lombok.*;


@Entity
@Table(name = "san_pham_hinh_anh")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SanPhamHinhAnhEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "ten_tap_tin", nullable = false)
    private String tenTapTin;

    @Column(name = "duong_dan", nullable = false)
    private String duongDan;

    @Column(name = "la_anh_bia")
    private Boolean laAnhBia = false;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "spct_id")
    private SanPhamChiTietEntity sanPhamChiTiet;
}
