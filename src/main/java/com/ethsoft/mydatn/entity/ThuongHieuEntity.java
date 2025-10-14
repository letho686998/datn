package com.ethsoft.mydatn.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "ThuongHieu")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ThuongHieuEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "ten_thuong_hieu", nullable = false, unique = true)
    private String tenThuongHieu;

//    @Column(name = "mo_ta")
//    private String moTa;

    @Column(name = "trang_thai")
    private Integer trangThai; // 1 = đang kinh doanh, 0 = ngừng
}
