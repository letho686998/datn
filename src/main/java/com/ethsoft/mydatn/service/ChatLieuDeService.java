package com.ethsoft.mydatn.service;

import com.ethsoft.mydatn.dto.ChatLieuDeDTO;

import java.util.List;

public interface ChatLieuDeService {
    List<ChatLieuDeDTO> getAll();

    ChatLieuDeDTO getById(Long id);

    ChatLieuDeDTO add(ChatLieuDeDTO dto);

    ChatLieuDeDTO update(Long id, ChatLieuDeDTO dto);

    void delete(Long id);
}
