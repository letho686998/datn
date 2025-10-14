package com.ethsoft.mydatn.service;

import com.ethsoft.mydatn.dto.DanhMucDTO;

import java.util.List;

public interface DanhMucService {
    List<DanhMucDTO> getAll();

    DanhMucDTO getById(Long id);

    DanhMucDTO add(DanhMucDTO dto);

    DanhMucDTO update(Long id, DanhMucDTO dto);

    void delete(Long id);
}
