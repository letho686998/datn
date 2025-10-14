package com.ethsoft.mydatn.repository;

import com.ethsoft.mydatn.entity.SanPhamHinhAnhEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface SanPhamHinhAnhRepository extends JpaRepository<SanPhamHinhAnhEntity, Long> {

    List<SanPhamHinhAnhEntity> findBySanPhamChiTiet_Id(Long spctId);

    @Transactional
    @Modifying(clearAutomatically = true, flushAutomatically = true)
    @Query("UPDATE SanPhamHinhAnhEntity i SET i.laAnhBia = false WHERE i.sanPhamChiTiet.id = :spctId")
    void clearCoverForProduct(@Param("spctId") Long spctId);


}
