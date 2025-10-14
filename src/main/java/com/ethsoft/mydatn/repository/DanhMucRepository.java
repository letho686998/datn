package com.ethsoft.mydatn.repository;

import com.ethsoft.mydatn.entity.DanhMucEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DanhMucRepository extends JpaRepository<DanhMucEntity, Long> {
    boolean existsByTenDanhMuc(String tenDanhMuc);
}
