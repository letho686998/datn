package com.ethsoft.mydatn.service.impl;

import com.ethsoft.mydatn.dto.ChatLieuDTO;
import com.ethsoft.mydatn.entity.ChatLieuEntity;
import com.ethsoft.mydatn.repository.ChatLieuRepository;
import com.ethsoft.mydatn.service.ChatLieuService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ChatLieuServiceImpl implements ChatLieuService {

    private final ChatLieuRepository repository;
    private final ModelMapper mapper;

    @Override
    public List<ChatLieuDTO> getAll() {
        return repository.findAll()
                .stream()
                .map(e -> mapper.map(e, ChatLieuDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public ChatLieuDTO getById(Long id) {
        return repository.findById(id)
                .map(e -> mapper.map(e, ChatLieuDTO.class))
                .orElse(null);
    }

    @Override
    public ChatLieuDTO add(ChatLieuDTO dto) {
        if (repository.existsByTenChatLieu(dto.getTenChatLieu())) {
            throw new RuntimeException("Tên chất liệu đã tồn tại!");
        }
        ChatLieuEntity entity = mapper.map(dto, ChatLieuEntity.class);
        return mapper.map(repository.save(entity), ChatLieuDTO.class);
    }

    @Override
    public ChatLieuDTO update(Long id, ChatLieuDTO dto) {
        ChatLieuEntity entity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Chất liệu không tồn tại"));
        entity.setTenChatLieu(dto.getTenChatLieu());
        entity.setTrangThai(dto.getTrangThai());
        return mapper.map(repository.save(entity), ChatLieuDTO.class);
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }
}
