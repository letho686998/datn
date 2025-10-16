package com.ethsoft.mydatn.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "ChatLieu")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ChatLieuEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "ten_chat_lieu", nullable = false, unique = true)
    private String tenChatLieu;

    @Column(name = "trang_thai")
    private Integer trangThai; // 1 = đang KD, 0 = ngừng
}
