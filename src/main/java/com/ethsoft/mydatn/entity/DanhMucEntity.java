package com.ethsoft.mydatn.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "DanhMuc")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DanhMucEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "ten_danh_muc", nullable = false, unique = true)
    private String tenDanhMuc;

//    @Column(name = "mo_ta")
//    private String moTa;

    @Column(name = "trang_thai")
    private Integer trangThai; // 1 = đang KD, 0 = ngừng
}
