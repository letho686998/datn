package com.ethsoft.mydatn.service.impl;

import com.ethsoft.mydatn.dto.DanhMucDTO;
import com.ethsoft.mydatn.entity.DanhMucEntity;
import com.ethsoft.mydatn.repository.DanhMucRepository;
import com.ethsoft.mydatn.service.DanhMucService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DanhMucServiceImpl implements DanhMucService {

    private final DanhMucRepository repository;
    private final ModelMapper mapper;

    @Override
    public List<DanhMucDTO> getAll() {
        return repository.findAll()
                .stream()
                .map(e -> mapper.map(e, DanhMucDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public DanhMucDTO getById(Long id) {
        return repository.findById(id)
                .map(e -> mapper.map(e, DanhMucDTO.class))
                .orElse(null);
    }

    @Override
    public DanhMucDTO add(DanhMucDTO dto) {
        DanhMucEntity entity = mapper.map(dto, DanhMucEntity.class);
        return mapper.map(repository.save(entity), DanhMucDTO.class);
    }

    @Override
    public DanhMucDTO update(Long id, DanhMucDTO dto) {
        DanhMucEntity existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Danh mục không tồn tại"));
        existing.setTenDanhMuc(dto.getTenDanhMuc());
//        existing.setMoTa(dto.getMoTa());
        existing.setTrangThai(dto.getTrangThai());
        return mapper.map(repository.save(existing), DanhMucDTO.class);
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }
}
