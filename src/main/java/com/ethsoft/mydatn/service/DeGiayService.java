package com.ethsoft.mydatn.service;

import com.ethsoft.mydatn.dto.DeGiayDTO;

import java.util.List;

public interface DeGiayService {
    List<DeGiayDTO> getAll();

    DeGiayDTO getById(Long id);

    DeGiayDTO add(DeGiayDTO dto);

    DeGiayDTO update(Long id, DeGiayDTO dto);

    void delete(Long id);
}
