package com.ethsoft.mydatn.controller.Api;

import com.ethsoft.mydatn.dto.KichCoDTO;
import com.ethsoft.mydatn.entity.KichCoEntity;
import com.ethsoft.mydatn.service.KichCoService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/kich-co")
@RequiredArgsConstructor
public class KichCoRestController {

    private final KichCoService service;
    private final ModelMapper mapper;

    @GetMapping("/getAll")
    public List<KichCoDTO> getAll() {
        return service.getAll().stream()
                .map(k -> mapper.map(k, KichCoDTO.class))
                .toList();
    }

    @GetMapping("/{id}")
    public KichCoDTO getById(@PathVariable Long id) {
        return mapper.map(service.getById(id), KichCoDTO.class);
    }

    @PostMapping("/add")
    public KichCoDTO add(@RequestBody KichCoDTO dto) {
        KichCoEntity entity = mapper.map(dto, KichCoEntity.class);
        return mapper.map(service.add(entity), KichCoDTO.class);
    }

    @PutMapping("/update/{id}")
    public KichCoDTO update(@PathVariable Long id, @RequestBody KichCoDTO dto) {
        KichCoEntity entity = mapper.map(dto, KichCoEntity.class);
        return mapper.map(service.update(id, entity), KichCoDTO.class);
    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable Long id) { service.delete(id); }
}
