package com.ethsoft.mydatn.service.impl;

import com.ethsoft.mydatn.dto.DeGiayDTO;
import com.ethsoft.mydatn.entity.DeGiayEntity;
import com.ethsoft.mydatn.repository.DeGiayRepository;
import com.ethsoft.mydatn.service.DeGiayService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DeGiayServiceImpl implements DeGiayService {

    private final DeGiayRepository repository;
    private final ModelMapper mapper;

    @Override
    public List<DeGiayDTO> getAll() {
        return repository.findAll()
                .stream()
                .map(e -> mapper.map(e, DeGiayDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public DeGiayDTO getById(Long id) {
        return repository.findById(id)
                .map(e -> mapper.map(e, DeGiayDTO.class))
                .orElse(null);
    }

    @Override
    public DeGiayDTO add(DeGiayDTO dto) {
        if (repository.existsByTenDeGiay(dto.getTenDeGiay())) {
            throw new RuntimeException("Tên đế giày đã tồn tại!");
        }
        DeGiayEntity entity = mapper.map(dto, DeGiayEntity.class);
        return mapper.map(repository.save(entity), DeGiayDTO.class);
    }

    @Override
    public DeGiayDTO update(Long id, DeGiayDTO dto) {
        DeGiayEntity entity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tên đế giày không tồn tại"));
        entity.setTenDeGiay(dto.getTenDeGiay());
        entity.setTrangThai(dto.getTrangThai());
        return mapper.map(repository.save(entity), DeGiayDTO.class);
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }
}
