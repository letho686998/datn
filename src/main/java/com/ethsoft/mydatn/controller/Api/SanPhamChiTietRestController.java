package com.ethsoft.mydatn.controller.Api;

import com.ethsoft.mydatn.dto.SanPhamChiTietDTO;
import com.ethsoft.mydatn.service.SanPhamChiTietService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/san-pham-chi-tiet")
@RequiredArgsConstructor
public class SanPhamChiTietRestController {

    private final SanPhamChiTietService service;

    @GetMapping("/getAll")
    public List<SanPhamChiTietDTO> getAll() {
        return service.getAll();
    }

    @GetMapping("/by-san-pham")
    public List<SanPhamChiTietDTO> getBySanPham(@RequestParam Long sanPhamId) {
        return service.getBySanPham(sanPhamId);
    }

    @GetMapping("/first-of-san-pham")
    public SanPhamChiTietDTO first(@RequestParam Long sanPhamId) {
        return service.getFirstOfSanPham(sanPhamId);
    }

    @GetMapping("/next-stt")
    public int nextIndex(@RequestParam Long sanPhamId) {
        return service.getNextIndex(sanPhamId);
    }

    @PostMapping("/add")
    public SanPhamChiTietDTO add(@RequestBody SanPhamChiTietDTO dto) {
        return service.add(dto);
    }

    @PutMapping("/update")
    public SanPhamChiTietDTO update(@RequestBody SanPhamChiTietDTO dto) {
        return service.update(dto);
    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
