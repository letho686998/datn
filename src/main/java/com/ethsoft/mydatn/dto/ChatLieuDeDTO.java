package com.ethsoft.mydatn.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ChatLieuDeDTO {
    private Long id;
    private String tenChatLieuDe;
    private Integer trangThai;
}
