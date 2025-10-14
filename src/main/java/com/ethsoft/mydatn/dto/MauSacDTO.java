package com.ethsoft.mydatn.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MauSacDTO {
    private Long id;
    private String tenMauSac;
    private String maMau;
    private Integer trangThai;
}
