package com.ethsoft.mydatn.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "kich_co")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class KichCoEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "ten_kich_co", nullable = false, length = 50)
    private String tenKichCo; // ví dụ: 38, 39, 40

    @Column(name = "trang_thai")
    private Integer trangThai = 1;
}
