package com.ethsoft.mydatn.service;

import com.ethsoft.mydatn.dto.ChatLieuDTO;

import java.util.List;

public interface ChatLieuService {
    List<ChatLieuDTO> getAll();

    ChatLieuDTO getById(Long id);

    ChatLieuDTO add(ChatLieuDTO dto);

    ChatLieuDTO update(Long id, ChatLieuDTO dto);

    void delete(Long id);
}
