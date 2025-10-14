package com.ethsoft.mydatn.service.impl;

import com.ethsoft.mydatn.dto.SanPhamChiTietDTO;
import com.ethsoft.mydatn.entity.SanPhamChiTietEntity;
import com.ethsoft.mydatn.entity.SanPhamHinhAnhEntity;
import com.ethsoft.mydatn.repository.KichCoRepository;
import com.ethsoft.mydatn.repository.MauSacRepository;
import com.ethsoft.mydatn.repository.SanPhamChiTietRepository;
import com.ethsoft.mydatn.repository.SanPhamRepository;
import com.ethsoft.mydatn.entity.*;
import com.ethsoft.mydatn.repository.*;
import com.ethsoft.mydatn.service.SanPhamChiTietService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SanPhamChiTietServiceImpl implements SanPhamChiTietService {

    private final SanPhamChiTietRepository spctRepo;
    private final SanPhamRepository sanPhamRepo;
    private final MauSacRepository mauSacRepo;
    private final KichCoRepository kichCoRepo;
    private final ModelMapper mapper;

    @Override
    public List<SanPhamChiTietDTO> getAll() {
        return spctRepo.findAll().stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Override
    public List<SanPhamChiTietDTO> getBySanPham(Long sanPhamId) {
        return spctRepo.findBySanPhamId(sanPhamId).stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Override
    public SanPhamChiTietDTO getFirstOfSanPham(Long sanPhamId) {
        return spctRepo.findFirstBySanPham_Id(sanPhamId).map(this::toDTO).orElse(null);
    }

    /**
     * ✅ Thêm sản phẩm chi tiết – có kiểm tra trùng (sanPham, mauSac, kichCo)
     */
    @Override
    @Transactional
    public SanPhamChiTietDTO add(SanPhamChiTietDTO dto) {
        // ⚠️ Kiểm tra xem đã tồn tại chưa
        boolean exists = spctRepo.existsBySanPham_IdAndMauSac_IdAndKichCo_Id(
                dto.getSanPhamId(),
                dto.getMauSacId(),
                dto.getKichCoId()
        );
        if (exists) {
            throw new RuntimeException("Sản phẩm chi tiết với Màu sắc và Kích cỡ này đã tồn tại!");
        }

        SanPhamChiTietEntity e = toEntity(dto);
        e.setSanPham(sanPhamRepo.findById(dto.getSanPhamId()).orElseThrow());
        e.setMauSac(mauSacRepo.findById(dto.getMauSacId()).orElseThrow());
        e.setKichCo(kichCoRepo.findById(dto.getKichCoId()).orElseThrow());

        return toDTO(spctRepo.save(e));
    }

    @Override
    public SanPhamChiTietDTO update(SanPhamChiTietDTO dto) {
        SanPhamChiTietEntity e = spctRepo.findById(dto.getId()).orElseThrow();
        e.setDonGia(dto.getDonGia());
        e.setSoLuongTon(dto.getSoLuongTon());
        e.setTrangThai(dto.getTrangThai());
        e.setMoTa(dto.getMoTa());
        e.setMauSac(mauSacRepo.findById(dto.getMauSacId()).orElseThrow());
        e.setKichCo(kichCoRepo.findById(dto.getKichCoId()).orElseThrow());
        e.setNguoiCapNhat(dto.getNguoiCapNhat());
        return toDTO(spctRepo.save(e));
    }

    @Override
    public void delete(Long id) {
        spctRepo.deleteById(id);
    }

    @Override
    public int getNextIndex(Long sanPhamId) {
        Integer idx = spctRepo.findNextIndex(sanPhamId);
        return (idx == null ? 0 : idx) + 1;
    }

    private SanPhamChiTietDTO toDTO(SanPhamChiTietEntity e) {
        SanPhamChiTietDTO dto = mapper.map(e, SanPhamChiTietDTO.class);
        dto.setSanPhamId(e.getSanPham().getId());
        dto.setTenSanPham(e.getSanPham().getTenSanPham());
        dto.setMauSacId(e.getMauSac().getId());
        dto.setTenMauSac(e.getMauSac().getTenMauSac());
        dto.setKichCoId(e.getKichCo().getId());
        dto.setTenKichCo(e.getKichCo().getTenKichCo());

        // 🔥 Lấy ảnh bìa (nếu có)
        if (e.getHinhAnhs() != null && !e.getHinhAnhs().isEmpty()) {
            e.getHinhAnhs().stream()
                    .filter(SanPhamHinhAnhEntity::getLaAnhBia)
                    .findFirst()
                    .ifPresent(img -> dto.setAnhBiaUrl(img.getDuongDan()));
        }

        return dto;
    }

    private SanPhamChiTietEntity toEntity(SanPhamChiTietDTO dto) {
        return mapper.map(dto, SanPhamChiTietEntity.class);
    }
}
