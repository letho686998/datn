package com.ethsoft.mydatn.service;

import com.ethsoft.mydatn.dto.ThuongHieuDTO;

import java.util.List;

public interface ThuongHieuService {
    List<ThuongHieuDTO> getAll();

    ThuongHieuDTO getById(Long id);

    ThuongHieuDTO add(ThuongHieuDTO dto);

    ThuongHieuDTO update(Long id, ThuongHieuDTO dto);

    void delete(Long id);
}
