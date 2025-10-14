package com.ethsoft.mydatn.service.impl;

import com.ethsoft.mydatn.dto.ChatLieuDeDTO;
import com.ethsoft.mydatn.entity.ChatLieuDeEntity;
import com.ethsoft.mydatn.repository.ChatLieuDeRepository;
import com.ethsoft.mydatn.service.ChatLieuDeService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ChatLieuDeServiceImpl implements ChatLieuDeService {

    private final ChatLieuDeRepository repository;
    private final ModelMapper mapper;

    @Override
    public List<ChatLieuDeDTO> getAll() {
        return repository.findAll()
                .stream()
                .map(e -> mapper.map(e, ChatLieuDeDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public ChatLieuDeDTO getById(Long id) {
        return repository.findById(id)
                .map(e -> mapper.map(e, ChatLieuDeDTO.class))
                .orElse(null);
    }

    @Override
    public ChatLieuDeDTO add(ChatLieuDeDTO dto) {
        ChatLieuDeEntity entity = mapper.map(dto, ChatLieuDeEntity.class);
        return mapper.map(repository.save(entity), ChatLieuDeDTO.class);
    }

    @Override
    public ChatLieuDeDTO update(Long id, ChatLieuDeDTO dto) {
        ChatLieuDeEntity entity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Chất liệu đế không tồn tại"));
        entity.setTenChatLieuDe(dto.getTenChatLieuDe());
        entity.setTrangThai(dto.getTrangThai());
        return mapper.map(repository.save(entity), ChatLieuDeDTO.class);
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }
}
