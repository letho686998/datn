package com.ethsoft.mydatn.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "mau_sac")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class MauSacEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "ten_mau_sac", nullable = false, length = 100)
    private String tenMauSac;

    @Column(name = "ma_mau", length = 20)
    private String maMau; // ví dụ: #FFFFFF

    @Column(name = "trang_thai")
    private Integer trangThai = 1;
}
