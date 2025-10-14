package com.ethsoft.mydatn.service.impl;

import com.ethsoft.mydatn.dto.XuatXuDTO;
import com.ethsoft.mydatn.entity.XuatXuEntity;
import com.ethsoft.mydatn.repository.XuatXuRepository;
import com.ethsoft.mydatn.service.XuatXuService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class XuatXuServiceImpl implements XuatXuService {

    private final XuatXuRepository repository;
    private final ModelMapper mapper;

    @Override
    public List<XuatXuDTO> getAll() {
        return repository.findAll()
                .stream()
                .map(e -> mapper.map(e, XuatXuDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public XuatXuDTO getById(Long id) {
        return repository.findById(id)
                .map(e -> mapper.map(e, XuatXuDTO.class))
                .orElse(null);
    }

    @Override
    public XuatXuDTO add(XuatXuDTO dto) {
        XuatXuEntity entity = mapper.map(dto, XuatXuEntity.class);
        return mapper.map(repository.save(entity), XuatXuDTO.class);
    }

    @Override
    public XuatXuDTO update(Long id, XuatXuDTO dto) {
        XuatXuEntity entity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Xuất xứ không tồn tại"));
        entity.setTenXuatXu(dto.getTenXuatXu());
        entity.setTrangThai(dto.getTrangThai());
        return mapper.map(repository.save(entity), XuatXuDTO.class);
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }
}
