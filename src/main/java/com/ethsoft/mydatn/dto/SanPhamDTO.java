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

    private Long thuongHieuId;
    private Long danhMucId;
    private Long chatLieuDeId;
    private Long chatLieuVaiId;
    private Long xuatXuId;

    private String tenThuongHieu;
    private String tenDanhMuc;
    private String tenChatLieuDe;
    private String tenChatLieuVai;
    private String tenXuatXu;
}
