package com.ethsoft.mydatn.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "XuatXu")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class XuatXuEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "ten_xuat_xu", nullable = false, unique = true)
    private String tenXuatXu;

    @Column(name = "trang_thai")
    private Integer trangThai; // 1 = đang KD, 0 = ngừng
}
