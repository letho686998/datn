package com.ethsoft.mydatn.repository;

import com.ethsoft.mydatn.entity.XuatXuEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface XuatXuRepository extends JpaRepository<XuatXuEntity, Long> {
    boolean existsByTenXuatXu(String tenXuatXu);
}
