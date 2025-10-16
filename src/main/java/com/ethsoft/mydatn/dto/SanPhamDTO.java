package com.ethsoft.mydatn.dto;

import lombok.*;

import java.time.LocalDateTime;

@Data
public class SanPhamDTO {
    private Long id;
    private String maSanPham;
    private String tenSanPham;
    private Integer trangThai;
    private LocalDateTime ngayTao;
    private Integer tongSoLuong; // ✅ Thêm dòng này

    private Long thuongHieuId;
    private Long danhMucId;
    private Long deGiayId;
    private Long chatLieuId;
    private Long xuatXuId;

    private String tenThuongHieu;
    private String tenDanhMuc;
    private String tenDeGiay;
    private String tenChatLieu;
    private String tenXuatXu;
}
