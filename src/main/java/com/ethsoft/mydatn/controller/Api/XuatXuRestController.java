package com.ethsoft.mydatn.controller.Api;

import com.ethsoft.mydatn.dto.XuatXuDTO;
import com.ethsoft.mydatn.service.XuatXuService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/xuat-xu")
@RequiredArgsConstructor
public class XuatXuRestController {

    private final XuatXuService service;

    @GetMapping("/getAll")
    public List<XuatXuDTO> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<XuatXuDTO> getById(@PathVariable Long id) {
        XuatXuDTO dto = service.getById(id);
        return dto != null ? ResponseEntity.ok(dto) : ResponseEntity.notFound().build();
    }

    @PostMapping("/add")
    public XuatXuDTO add(@RequestBody XuatXuDTO dto) {
        return service.add(dto);
    }

    @PutMapping("/update/{id}")
    public XuatXuDTO update(@PathVariable Long id, @RequestBody XuatXuDTO dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}

