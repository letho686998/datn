package com.ethsoft.mydatn.service.impl;

import com.ethsoft.mydatn.dto.SanPhamHinhAnhDTO;
import com.ethsoft.mydatn.entity.SanPhamHinhAnhEntity;
import com.ethsoft.mydatn.repository.SanPhamChiTietRepository;
import com.ethsoft.mydatn.repository.SanPhamHinhAnhRepository;
import com.ethsoft.mydatn.service.SanPhamHinhAnhService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SanPhamHinhAnhServiceImpl implements SanPhamHinhAnhService {

    private final SanPhamHinhAnhRepository hinhAnhRepo;
    private final SanPhamChiTietRepository spctRepo;
    private final ModelMapper mapper;

    // ✅ Đường dẫn upload ảnh
    private static final String UPLOAD_DIR = System.getProperty("user.dir") + File.separator + "uploads";
    private static final String PUBLIC_BASE = "/uploads";

    /* =====================================================
     * 1️⃣ LẤY DANH SÁCH ẢNH THEO SPCT
     * ===================================================== */
    @Override
    public List<SanPhamHinhAnhDTO> getBySanPhamChiTiet(Long spctId) {
        return hinhAnhRepo.findBySanPhamChiTiet_Id(spctId).stream()
                .map(e -> {
                    SanPhamHinhAnhDTO dto = mapper.map(e, SanPhamHinhAnhDTO.class);
                    // Đồng nhất URL ảnh trả về
                    if (dto.getDuongDan() != null && !dto.getDuongDan().startsWith(PUBLIC_BASE)) {
                        dto.setDuongDan(PUBLIC_BASE + "/" + dto.getDuongDan().replace("\\", "/").replaceAll("^/+", ""));
                    }
                    return dto;
                })
                .collect(Collectors.toList());
    }

    /* =====================================================
     * 2️⃣ UPLOAD NHIỀU ẢNH
     * (KHÔNG SET ẢNH BÌA TRỰC TIẾP — CHỜ API setCover GỌI RIÊNG)
     * ===================================================== */
    @Override
    @Transactional
    public List<SanPhamHinhAnhDTO> uploadImages(Long spctId, List<MultipartFile> files, String coverName) {
        var spct = spctRepo.findById(spctId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy SPCT id=" + spctId));

        // ✅ Tạo thư mục nếu chưa có
        File dir = new File(UPLOAD_DIR);
        if (!dir.exists() && !dir.mkdirs()) {
            throw new RuntimeException("Không thể tạo thư mục upload: " + UPLOAD_DIR);
        }

        List<SanPhamHinhAnhDTO> results = new java.util.ArrayList<>();

        for (MultipartFile file : files) {
            if (file.isEmpty()) continue;

            String original = file.getOriginalFilename();
            String safeName = UUID.randomUUID() + "_" + (original == null ? "image" : original).replaceAll("\\s+", "_");
            File dest = new File(dir, safeName);

            try {
                file.transferTo(dest);
            } catch (IOException e) {
                throw new RuntimeException("Lỗi khi lưu file ảnh: " + safeName, e);
            }

            // ✅ Chỉ lưu ảnh, KHÔNG set ảnh bìa ở đây
            String fileUrl = (PUBLIC_BASE + "/" + safeName).replace("//", "/");

            SanPhamHinhAnhEntity entity = SanPhamHinhAnhEntity.builder()
                    .tenTapTin(safeName)
                    .duongDan(fileUrl)
                    .laAnhBia(false) // ❗ luôn false ở bước upload
                    .sanPhamChiTiet(spct)
                    .build();

            entity = hinhAnhRepo.save(entity);
            results.add(mapper.map(entity, SanPhamHinhAnhDTO.class));
        }

        return results;
    }

    /* =====================================================
     * 3️⃣ XÓA ẢNH
     * ===================================================== */
    @Override
    public void delete(Long id) {
        var img = hinhAnhRepo.findById(id).orElse(null);
        if (img != null) {
            String url = img.getDuongDan();
            String fileName = url != null ? url.substring(url.lastIndexOf('/') + 1) : null;
            if (fileName != null) {
                try {
                    Files.deleteIfExists(new File(UPLOAD_DIR, fileName).toPath());
                } catch (Exception ignored) {}
            }
            hinhAnhRepo.deleteById(id);
        }
    }

    /* =====================================================
     * 4️⃣ ĐẶT ẢNH BÌA DUY NHẤT
     * ===================================================== */
    @Override
    @Transactional
    public void setCover(Long spctId, Long imageId) {
        // ✅ Bỏ cờ cover của toàn bộ ảnh khác trong cùng SPCT
        hinhAnhRepo.clearCoverForProduct(spctId);

        // ✅ Đặt 1 ảnh duy nhất làm ảnh bìa
        var img = hinhAnhRepo.findById(imageId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy ảnh id=" + imageId));
        img.setLaAnhBia(true);
        hinhAnhRepo.save(img);
    }
}
