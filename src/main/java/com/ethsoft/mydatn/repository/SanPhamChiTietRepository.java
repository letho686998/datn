package com.ethsoft.mydatn.repository;

import com.ethsoft.mydatn.entity.SanPhamChiTietEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface SanPhamChiTietRepository extends JpaRepository<SanPhamChiTietEntity, Long> {
    boolean existsBySanPham_IdAndMauSac_IdAndKichCo_Id(Long sanPhamId, Long mauSacId, Long kichCoId);

    @Query("SELECT s FROM SanPhamChiTietEntity s WHERE s.sanPham.id = :sanPhamId")
    List<SanPhamChiTietEntity> findBySanPhamId(Long sanPhamId);

    @Query("SELECT MAX(CAST(SUBSTRING(s.maSPCT, LENGTH(s.sanPham.maSanPham) + 2) AS int)) FROM SanPhamChiTietEntity s WHERE s.sanPham.id = :sanPhamId")
    Integer findNextIndex(Long sanPhamId);

    @Query("SELECT COALESCE(SUM(spct.soLuongTon), 0) FROM SanPhamChiTietEntity spct WHERE spct.sanPham.id = :sanPhamId")
    Integer tongSoLuongBySanPham(@Param("sanPhamId") Long sanPhamId);

    Optional<SanPhamChiTietEntity> findFirstBySanPham_Id(Long sanPhamId);
}
