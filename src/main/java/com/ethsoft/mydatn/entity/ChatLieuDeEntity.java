package com.ethsoft.mydatn.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "ChatLieuDe")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ChatLieuDeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "ten_chat_lieu_de", nullable = false, unique = true)
    private String tenChatLieuDe;

    @Column(name = "trang_thai")
    private Integer trangThai; // 1 = đang KD, 0 = ngừng
}
