package com.ethsoft.mydatn.service.impl;

import com.ethsoft.mydatn.entity.KichCoEntity;
import com.ethsoft.mydatn.repository.KichCoRepository;
import com.ethsoft.mydatn.service.KichCoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class KichCoServiceImpl implements KichCoService {

    private final KichCoRepository repo;

    @Override
    public List<KichCoEntity> getAll() {
        return repo.findAll();
    }

    @Override
    public KichCoEntity getById(Long id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public KichCoEntity add(KichCoEntity entity) {
        if (entity.getTrangThai() == null) entity.setTrangThai(1);
        return repo.save(entity);
    }

    @Override
    public KichCoEntity update(Long id, KichCoEntity entity) {
        KichCoEntity current = repo.findById(id).orElseThrow(() -> new RuntimeException("Không tìm thấy kích cỡ ID: " + id));
        current.setTenKichCo(entity.getTenKichCo());
        current.setTrangThai(entity.getTrangThai());
        return repo.save(current);
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }
}
