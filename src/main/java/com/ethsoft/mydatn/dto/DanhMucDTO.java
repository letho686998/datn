package com.ethsoft.mydatn.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DanhMucDTO {
    private Long id;
    private String tenDanhMuc;
    //    private String moTa;
    private Integer trangThai;
}

