package com.ethsoft.mydatn.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "DeGiay")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DeGiayEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "ten_de_giay", nullable = false, unique = true)
    private String tenDeGiay;

    @Column(name = "trang_thai")
    private Integer trangThai; // 1 = đang KD, 0 = ngừng

}
