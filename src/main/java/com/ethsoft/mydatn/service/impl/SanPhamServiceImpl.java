package com.ethsoft.mydatn.service.impl;

import com.ethsoft.mydatn.dto.SanPhamDTO;
import com.ethsoft.mydatn.entity.SanPhamEntity;
import com.ethsoft.mydatn.repository.*;
import com.ethsoft.mydatn.service.SanPhamService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SanPhamServiceImpl implements SanPhamService {

    private final SanPhamRepository sanPhamRepo;
    private final ThuongHieuRepository thuongHieuRepo;
    private final DanhMucRepository danhMucRepo;
    private final DeGiayRepository chatLieuDeRepo;
    private final ChatLieuRepository chatLieuVaiRepo;
    private final XuatXuRepository xuatXuRepo;
    private final ModelMapper mapper;
    private final SanPhamChiTietRepository sanPhamChiTietRepository;

    @Override
    public List<SanPhamDTO> getAll() {
        return sanPhamRepo.findAll()
                .stream()
                .map(sp -> {
                    SanPhamDTO dto = new SanPhamDTO();
                    dto.setId(sp.getId());
                    dto.setMaSanPham(sp.getMaSanPham());
                    dto.setTenSanPham(sp.getTenSanPham());
                    dto.setTrangThai(sp.getTrangThai());
                    dto.setNgayTao(sp.getNgayTao());

                    // ✅ Gọi hàm tổng số lượng
                    Integer tong = sanPhamChiTietRepository.tongSoLuongBySanPham(sp.getId());
                    dto.setTongSoLuong(tong);

                    dto.setTenThuongHieu(sp.getThuongHieu() != null ? sp.getThuongHieu().getTenThuongHieu() : "-");
                    dto.setTenDanhMuc(sp.getDanhMuc() != null ? sp.getDanhMuc().getTenDanhMuc() : "-");
                    dto.setTenDeGiay(sp.getDeGiay() != null ? sp.getDeGiay().getTenDeGiay() : "-");
                    dto.setTenChatLieu(sp.getChatLieu() != null ? sp.getChatLieu().getTenChatLieu() : "-");
                    dto.setTenXuatXu(sp.getXuatXu() != null ? sp.getXuatXu().getTenXuatXu() : "-");

                    dto.setThuongHieuId(sp.getThuongHieu() != null ? sp.getThuongHieu().getId() : null);
                    dto.setDanhMucId(sp.getDanhMuc() != null ? sp.getDanhMuc().getId() : null);
                    dto.setDeGiayId(sp.getDeGiay() != null ? sp.getDeGiay().getId() : null);
                    dto.setChatLieuId(sp.getChatLieu() != null ? sp.getChatLieu().getId() : null);
                    dto.setXuatXuId(sp.getXuatXu() != null ? sp.getXuatXu().getId() : null);

                    return dto;
                })
                .collect(Collectors.toList());
    }

    @Override
    public SanPhamDTO getById(Long id) {
        return sanPhamRepo.findById(id)
                .map(sp -> {
                    SanPhamDTO dto = mapper.map(sp, SanPhamDTO.class);
                    if (sp.getThuongHieu() != null) dto.setTenThuongHieu(sp.getThuongHieu().getTenThuongHieu());
                    if (sp.getDanhMuc() != null) dto.setTenDanhMuc(sp.getDanhMuc().getTenDanhMuc());
                    if (sp.getDeGiay() != null) dto.setTenDeGiay(sp.getDeGiay().getTenDeGiay());
                    if (sp.getChatLieu() != null) dto.setTenChatLieu(sp.getChatLieu().getTenChatLieu());
                    if (sp.getXuatXu() != null) dto.setTenXuatXu(sp.getXuatXu().getTenXuatXu());
                    return dto;
                }).orElse(null);
    }

    @Override
    public SanPhamDTO add(SanPhamDTO dto) {
        SanPhamEntity entity = mapper.map(dto, SanPhamEntity.class);

        // 🔹 Sinh mã tự động
        String newCode = generateNewMaSanPham();
        entity.setMaSanPham(newCode);

        entity.setNgayTao(java.time.LocalDateTime.now());

        if (dto.getThuongHieuId() != null)
            entity.setThuongHieu(thuongHieuRepo.findById(dto.getThuongHieuId()).orElse(null));
        if (dto.getDanhMucId() != null)
            entity.setDanhMuc(danhMucRepo.findById(dto.getDanhMucId()).orElse(null));
        if (dto.getDeGiayId() != null)
            entity.setDeGiay(chatLieuDeRepo.findById(dto.getDeGiayId()).orElse(null));
        if (dto.getChatLieuId() != null)
            entity.setChatLieu(chatLieuVaiRepo.findById(dto.getChatLieuId()).orElse(null));
        if (dto.getXuatXuId() != null)
            entity.setXuatXu(xuatXuRepo.findById(dto.getXuatXuId()).orElse(null));

        SanPhamEntity saved = sanPhamRepo.save(entity);
        return mapper.map(saved, SanPhamDTO.class);
    }

    @Override
    public SanPhamDTO update(Long id, SanPhamDTO dto) {
        SanPhamEntity entity = sanPhamRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy sản phẩm ID: " + id));

        entity.setTenSanPham(dto.getTenSanPham());
        entity.setTrangThai(dto.getTrangThai());

        if (dto.getThuongHieuId() != null)
            entity.setThuongHieu(thuongHieuRepo.findById(dto.getThuongHieuId()).orElse(null));
        if (dto.getDanhMucId() != null)
            entity.setDanhMuc(danhMucRepo.findById(dto.getDanhMucId()).orElse(null));
        if (dto.getDeGiayId() != null)
            entity.setDeGiay(chatLieuDeRepo.findById(dto.getDeGiayId()).orElse(null));
        if (dto.getChatLieuId() != null)
            entity.setChatLieu(chatLieuVaiRepo.findById(dto.getChatLieuId()).orElse(null));
        if (dto.getXuatXuId() != null)
            entity.setXuatXu(xuatXuRepo.findById(dto.getXuatXuId()).orElse(null));

        SanPhamEntity updated = sanPhamRepo.save(entity);
        return mapper.map(updated, SanPhamDTO.class);
    }

    @Override
    public void delete(Long id) {
        try {
            sanPhamRepo.deleteById(id);
        } catch (org.springframework.dao.DataIntegrityViolationException e) {
            throw new RuntimeException("Sản phẩm đang được tham chiếu bởi bảng khác (VD: sản phẩm chi tiết, hình ảnh, ...).");
        } catch (Exception e) {
            throw new RuntimeException("Lỗi khi xóa sản phẩm: " + e.getMessage());
        }
    }


    @Override
    public String generateNextMaSanPham() {
        return generateNewMaSanPham();
    }

    // ===============================
    // 🔹 Hàm sinh mã tự động
    // ===============================
    private synchronized String generateNewMaSanPham() {
        String prefix = "SP";
        String maxCode = sanPhamRepo.findMaxMaSanPham(); // VD: SP009

        if (maxCode == null) {
            return prefix + "001";
        }

        String numberPart = maxCode.replace(prefix, "");
        int number;
        try {
            number = Integer.parseInt(numberPart);
        } catch (NumberFormatException e) {
            number = 0;
        }
        int nextNumber = number + 1;
        return prefix + String.format("%03d", nextNumber);
    }
}
