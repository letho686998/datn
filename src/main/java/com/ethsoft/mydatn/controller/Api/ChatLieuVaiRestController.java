package com.ethsoft.mydatn.controller.Api;

import com.ethsoft.mydatn.dto.ChatLieuVaiDTO;
import com.ethsoft.mydatn.service.ChatLieuVaiService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/chat-lieu-vai")
@RequiredArgsConstructor
public class ChatLieuVaiRestController {

    private final ChatLieuVaiService service;

    @GetMapping("/getAll")
    public List<ChatLieuVaiDTO> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ChatLieuVaiDTO> getById(@PathVariable Long id) {
        ChatLieuVaiDTO dto = service.getById(id);
        return dto != null ? ResponseEntity.ok(dto) : ResponseEntity.notFound().build();
    }

    @PostMapping("/add")
    public ChatLieuVaiDTO add(@RequestBody ChatLieuVaiDTO dto) {
        return service.add(dto);
    }

    @PutMapping("/update/{id}")
    public ChatLieuVaiDTO update(@PathVariable Long id, @RequestBody ChatLieuVaiDTO dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
