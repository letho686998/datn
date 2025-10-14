package com.ethsoft.mydatn.repository;

import com.ethsoft.mydatn.entity.ChatLieuDeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ChatLieuDeRepository extends JpaRepository<ChatLieuDeEntity, Long> {
    boolean existsByTenChatLieuDe(String tenChatLieuDe);
}
