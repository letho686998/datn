package com.ethsoft.mydatn.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ThuongHieuDTO {
    private Long id;
    private String tenThuongHieu;
    private String moTa;
    private Integer trangThai;
}
