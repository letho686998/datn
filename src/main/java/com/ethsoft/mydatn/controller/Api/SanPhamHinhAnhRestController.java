package com.ethsoft.mydatn.controller.Api;

import com.ethsoft.mydatn.dto.SanPhamHinhAnhDTO;
import com.ethsoft.mydatn.service.SanPhamHinhAnhService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/san-pham-chi-tiet/anh")
@RequiredArgsConstructor
public class SanPhamHinhAnhRestController {

    private final SanPhamHinhAnhService service;

    /* =====================================================
     * 1️⃣ LẤY ẢNH THEO SPCT
     * ===================================================== */
    @GetMapping("/{spctId}")
    public List<SanPhamHinhAnhDTO> getBySPCT(@PathVariable Long spctId) {
        return service.getBySanPhamChiTiet(spctId);
    }

    /* =====================================================
     * 2️⃣ UPLOAD ẢNH
     * (Upload xong KHÔNG setCover — chờ JS gọi API set-cover)
     * ===================================================== */
    @PostMapping("/upload/{spctId}")
    public List<SanPhamHinhAnhDTO> upload(
            @PathVariable Long spctId,
            @RequestParam("files") List<MultipartFile> files,
            @RequestParam(value = "cover", required = false) String cover) {
        // ❗cover chỉ được gửi để JS biết ảnh nào sẽ đặt bìa sau, backend bỏ qua giá trị này.
        return service.uploadImages(spctId, files, null);
    }

    /* =====================================================
     * 3️⃣ XÓA ẢNH
     * ===================================================== */
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

    /* =====================================================
     * 4️⃣ SET ẢNH BÌA DUY NHẤT
     * ===================================================== */
    @PostMapping("/set-cover")
    public void setCover(@RequestParam Long spctId, @RequestParam Long imageId) {
        service.setCover(spctId, imageId);
    }
}
