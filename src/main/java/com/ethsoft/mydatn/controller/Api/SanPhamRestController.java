package com.ethsoft.mydatn.controller.Api;

import com.ethsoft.mydatn.dto.SanPhamDTO;
import com.ethsoft.mydatn.service.SanPhamService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/san-pham")
@RequiredArgsConstructor
public class SanPhamRestController {

    private final SanPhamService sanPhamService;

    @GetMapping("/getAll")
    public List<SanPhamDTO> getAll() {
        return sanPhamService.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<SanPhamDTO> getById(@PathVariable Long id) {
        SanPhamDTO dto = sanPhamService.getById(id);
        return dto != null ? ResponseEntity.ok(dto) : ResponseEntity.notFound().build();
    }

    @PostMapping("/add")
    public ResponseEntity<?> add(@RequestBody SanPhamDTO dto) {
        try {
            SanPhamDTO saved = sanPhamService.add(dto);
            return ResponseEntity.ok(saved);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().body("Lỗi khi thêm sản phẩm: " + e.getMessage());
        }
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody SanPhamDTO dto) {
        try {
            SanPhamDTO updated = sanPhamService.update(id, dto);
            return ResponseEntity.ok(updated);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().body("Lỗi khi cập nhật sản phẩm: " + e.getMessage());
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        try {
            sanPhamService.delete(id);
            return ResponseEntity.ok("Đã xóa sản phẩm thành công!");
        } catch (RuntimeException ex) {
            if (ex.getMessage().contains("tham chiếu")) {
                // ⚠️ Trả về lỗi 409 Conflict
                return ResponseEntity.status(409).body(ex.getMessage());
            }
            ex.printStackTrace();
            return ResponseEntity.internalServerError().body("❌ " + ex.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().body("❌ Lỗi không xác định khi xóa sản phẩm!");
        }
    }


    // 🔹 API sinh mã kế tiếp
    @GetMapping("/next-code")
    public ResponseEntity<String> getNextMaSanPham() {
        try {
            String nextCode = sanPhamService.generateNextMaSanPham();
            return ResponseEntity.ok(nextCode);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().body("Lỗi khi sinh mã sản phẩm mới!");
        }
    }
}
