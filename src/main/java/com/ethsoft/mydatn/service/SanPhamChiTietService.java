package com.ethsoft.mydatn.service;

import com.ethsoft.mydatn.dto.SanPhamChiTietDTO;
import java.util.List;

public interface SanPhamChiTietService {
    List<SanPhamChiTietDTO> getAll();
    List<SanPhamChiTietDTO> getBySanPham(Long sanPhamId);
    SanPhamChiTietDTO getFirstOfSanPham(Long sanPhamId);
    SanPhamChiTietDTO add(SanPhamChiTietDTO dto);
    SanPhamChiTietDTO update(SanPhamChiTietDTO dto);
    void delete(Long id);
    int getNextIndex(Long sanPhamId);
}
