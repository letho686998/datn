package com.ethsoft.mydatn.service;

import com.ethsoft.mydatn.dto.SanPhamDTO;

import java.util.List;

public interface SanPhamService {

    List<SanPhamDTO> getAll();

    SanPhamDTO getById(Long id);

    SanPhamDTO add(SanPhamDTO dto);

    SanPhamDTO update(Long id, SanPhamDTO dto);

    void delete(Long id);

    String generateNextMaSanPham(); // 🔹 mới thêm
}
