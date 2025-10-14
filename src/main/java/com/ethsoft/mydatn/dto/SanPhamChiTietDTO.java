package com.ethsoft.mydatn.dto;

import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SanPhamChiTietDTO {
    private Long id;
    private String maSPCT;
    private Long sanPhamId;
    private String tenSanPham;
    private Long mauSacId;
    private String tenMauSac;
    private Long kichCoId;
    private String tenKichCo;
    private Integer trangThai;
    private Integer soLuongTon;
    private BigDecimal donGia;
    private String moTa;
    private String nguoiTao;
    private String nguoiCapNhat;
    private LocalDateTime ngayTao;
    private LocalDateTime ngayCapNhat;
    private String anhBiaUrl;
}
