package com.ethsoft.mydatn.repository;

import com.ethsoft.mydatn.entity.ChatLieuVaiEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ChatLieuVaiRepository extends JpaRepository<ChatLieuVaiEntity, Long> {
    boolean existsByTenChatLieuVai(String tenChatLieuVai);
}
