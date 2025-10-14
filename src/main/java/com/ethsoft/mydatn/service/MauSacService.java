package com.ethsoft.mydatn.service;

import com.ethsoft.mydatn.entity.MauSacEntity;

import java.util.List;

public interface MauSacService {
    List<MauSacEntity> getAll();
    MauSacEntity getById(Long id);
    MauSacEntity add(MauSacEntity entity);
    MauSacEntity update(Long id, MauSacEntity entity);
    void delete(Long id);
}
