package com.ethsoft.mydatn.service;

import com.ethsoft.mydatn.dto.XuatXuDTO;

import java.util.List;

public interface XuatXuService {
    List<XuatXuDTO> getAll();

    XuatXuDTO getById(Long id);

    XuatXuDTO add(XuatXuDTO dto);

    XuatXuDTO update(Long id, XuatXuDTO dto);

    void delete(Long id);
}
