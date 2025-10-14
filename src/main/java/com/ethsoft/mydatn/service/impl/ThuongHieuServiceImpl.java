package com.ethsoft.mydatn.service.impl;

import com.ethsoft.mydatn.dto.ThuongHieuDTO;
import com.ethsoft.mydatn.entity.ThuongHieuEntity;
import com.ethsoft.mydatn.repository.ThuongHieuRepository;
import com.ethsoft.mydatn.service.ThuongHieuService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ThuongHieuServiceImpl implements ThuongHieuService {

    private final ThuongHieuRepository repository;
    private final ModelMapper mapper;

    @Override
    public List<ThuongHieuDTO> getAll() {
        return repository.findAll()
                .stream()
                .map(e -> mapper.map(e, ThuongHieuDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public ThuongHieuDTO getById(Long id) {
        return repository.findById(id)
                .map(e -> mapper.map(e, ThuongHieuDTO.class))
                .orElse(null);
    }

    @Override
    public ThuongHieuDTO add(ThuongHieuDTO dto) {
        ThuongHieuEntity entity = mapper.map(dto, ThuongHieuEntity.class);
        return mapper.map(repository.save(entity), ThuongHieuDTO.class);
    }

    @Override
    public ThuongHieuDTO update(Long id, ThuongHieuDTO dto) {
        ThuongHieuEntity entity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Thương hiệu không tồn tại"));
        entity.setTenThuongHieu(dto.getTenThuongHieu());
//        entity.setMoTa(dto.getMoTa());
        entity.setTrangThai(dto.getTrangThai());
        return mapper.map(repository.save(entity), ThuongHieuDTO.class);
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }
}
