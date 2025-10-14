package com.ethsoft.mydatn.service;

import com.ethsoft.mydatn.dto.SanPhamHinhAnhDTO;
import org.springframework.web.multipart.MultipartFile;
import java.util.List;

public interface SanPhamHinhAnhService {
    List<SanPhamHinhAnhDTO> getBySanPhamChiTiet(Long spctId);
    List<SanPhamHinhAnhDTO> uploadImages(Long spctId, List<MultipartFile> files, String coverName);
    void delete(Long id);
    void setCover(Long spctId, Long imageId);
}
