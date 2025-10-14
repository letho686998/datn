package com.ethsoft.mydatn.controller.Api;

import com.ethsoft.mydatn.dto.MauSacDTO;
import com.ethsoft.mydatn.entity.MauSacEntity;
import com.ethsoft.mydatn.service.MauSacService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/mau-sac")
@RequiredArgsConstructor
public class MauSacRestController {

    private final MauSacService service;
    private final ModelMapper mapper;

    @GetMapping("/getAll")
    public List<MauSacDTO> getAll() {
        return service.getAll().stream()
                .map(ms -> mapper.map(ms, MauSacDTO.class))
                .toList();
    }

    @GetMapping("/{id}")
    public MauSacDTO getById(@PathVariable Long id) {
        return mapper.map(service.getById(id), MauSacDTO.class);
    }

    @PostMapping("/add")
    public MauSacDTO add(@RequestBody MauSacDTO dto) {
        MauSacEntity entity = mapper.map(dto, MauSacEntity.class);
        return mapper.map(service.add(entity), MauSacDTO.class);
    }

    @PutMapping("/update/{id}")
    public MauSacDTO update(@PathVariable Long id, @RequestBody MauSacDTO dto) {
        MauSacEntity entity = mapper.map(dto, MauSacEntity.class);
        return mapper.map(service.update(id, entity), MauSacDTO.class);
    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable Long id) { service.delete(id); }
}
