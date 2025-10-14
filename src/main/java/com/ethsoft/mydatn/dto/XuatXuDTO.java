package com.ethsoft.mydatn.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class XuatXuDTO {
    private Long id;
    private String tenXuatXu;
    private Integer trangThai;
}
