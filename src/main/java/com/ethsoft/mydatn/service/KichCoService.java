package com.ethsoft.mydatn.service;

import com.ethsoft.mydatn.entity.KichCoEntity;

import java.util.List;

public interface KichCoService {
    List<KichCoEntity> getAll();
    KichCoEntity getById(Long id);
    KichCoEntity add(KichCoEntity entity);
    KichCoEntity update(Long id, KichCoEntity entity);
    void delete(Long id);
}
