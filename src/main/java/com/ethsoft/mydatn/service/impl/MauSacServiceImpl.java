package com.ethsoft.mydatn.service.impl;

import com.ethsoft.mydatn.entity.MauSacEntity;
import com.ethsoft.mydatn.repository.MauSacRepository;
import com.ethsoft.mydatn.service.MauSacService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MauSacServiceImpl implements MauSacService {

    private final MauSacRepository repo;

    @Override
    public List<MauSacEntity> getAll() {
        return repo.findAll();
    }

    @Override
    public MauSacEntity getById(Long id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public MauSacEntity add(MauSacEntity entity) {
        if (entity.getTrangThai() == null) entity.setTrangThai(1);
        return repo.save(entity);
    }

    @Override
    public MauSacEntity update(Long id, MauSacEntity entity) {
        MauSacEntity current = repo.findById(id).orElseThrow(() -> new RuntimeException("Không tìm thấy màu sắc ID: " + id));
        current.setTenMauSac(entity.getTenMauSac());
        current.setMaMau(entity.getMaMau());
        current.setTrangThai(entity.getTrangThai());
        return repo.save(current);
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }
}
