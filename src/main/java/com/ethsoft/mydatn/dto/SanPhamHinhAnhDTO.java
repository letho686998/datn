package com.ethsoft.mydatn.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class SanPhamHinhAnhDTO {
    private Long id;

    // Giữ nguyên tên cũ (nếu nơi khác đang dùng)
    private String tenTapTin;
    private String duongDan;

    private Boolean laAnhBia;
    private Long sanPhamChiTietId;

    // ✅ Thêm alias cho FE: url & isCover
    @JsonProperty("url")
    public String getUrl() {
        return duongDan;
    }

    @JsonProperty("isCover")
    public Boolean getIsCover() {
        return laAnhBia;
    }
}
