package com.ethsoft.mydatn.service.impl;

import com.ethsoft.mydatn.dto.ChatLieuVaiDTO;
import com.ethsoft.mydatn.entity.ChatLieuVaiEntity;
import com.ethsoft.mydatn.repository.ChatLieuVaiRepository;
import com.ethsoft.mydatn.service.ChatLieuVaiService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ChatLieuVaiServiceImpl implements ChatLieuVaiService {

    private final ChatLieuVaiRepository repository;
    private final ModelMapper mapper;

    @Override
    public List<ChatLieuVaiDTO> getAll() {
        return repository.findAll()
                .stream()
                .map(e -> mapper.map(e, ChatLieuVaiDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public ChatLieuVaiDTO getById(Long id) {
        return repository.findById(id)
                .map(e -> mapper.map(e, ChatLieuVaiDTO.class))
                .orElse(null);
    }

    @Override
    public ChatLieuVaiDTO add(ChatLieuVaiDTO dto) {
        ChatLieuVaiEntity entity = mapper.map(dto, ChatLieuVaiEntity.class);
        return mapper.map(repository.save(entity), ChatLieuVaiDTO.class);
    }

    @Override
    public ChatLieuVaiDTO update(Long id, ChatLieuVaiDTO dto) {
        ChatLieuVaiEntity entity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Chất liệu vải không tồn tại"));
        entity.setTenChatLieuVai(dto.getTenChatLieuVai());
        entity.setTrangThai(dto.getTrangThai());
        return mapper.map(repository.save(entity), ChatLieuVaiDTO.class);
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }
}
