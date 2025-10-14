package com.ethsoft.mydatn.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ChatLieuVaiDTO {
    private Long id;
    private String tenChatLieuVai;
    private Integer trangThai;
}
