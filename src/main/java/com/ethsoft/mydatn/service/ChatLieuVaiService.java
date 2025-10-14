package com.ethsoft.mydatn.service;

import com.ethsoft.mydatn.dto.ChatLieuVaiDTO;

import java.util.List;

public interface ChatLieuVaiService {
    List<ChatLieuVaiDTO> getAll();

    ChatLieuVaiDTO getById(Long id);

    ChatLieuVaiDTO add(ChatLieuVaiDTO dto);

    ChatLieuVaiDTO update(Long id, ChatLieuVaiDTO dto);

    void delete(Long id);
}
