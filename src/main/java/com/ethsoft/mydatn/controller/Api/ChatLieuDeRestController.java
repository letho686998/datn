package com.ethsoft.mydatn.controller.Api;

import com.ethsoft.mydatn.dto.ChatLieuDeDTO;
import com.ethsoft.mydatn.service.ChatLieuDeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/chat-lieu-de")
@RequiredArgsConstructor
public class ChatLieuDeRestController {

    private final ChatLieuDeService service;

    @GetMapping("/getAll")
    public List<ChatLieuDeDTO> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ChatLieuDeDTO> getById(@PathVariable Long id) {
        ChatLieuDeDTO dto = service.getById(id);
        return dto != null ? ResponseEntity.ok(dto) : ResponseEntity.notFound().build();
    }

    @PostMapping("/add")
    public ChatLieuDeDTO add(@RequestBody ChatLieuDeDTO dto) {
        return service.add(dto);
    }

    @PutMapping("/update/{id}")
    public ChatLieuDeDTO update(@PathVariable Long id, @RequestBody ChatLieuDeDTO dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
