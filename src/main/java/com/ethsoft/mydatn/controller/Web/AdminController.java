package com.ethsoft.mydatn.controller.Web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

@Controller
@RequestMapping("/admin")
public class AdminController {

    // Trang chủ admin
    @GetMapping("")
    public ModelAndView home() {
        return new ModelAndView("admin/adminWeb/home");
    }

    // Trang quản lý sản phẩm
    @GetMapping("/san-pham")
    public ModelAndView sanpham() {
        return new ModelAndView("admin/adminWeb/sanpham");
    }
    @GetMapping("/san-pham/san-pham-chi-tiet")
    public ModelAndView view(@RequestParam(required = false) Long id) {
        ModelAndView mav = new ModelAndView("admin/adminWeb/sanphamchitiet");
        mav.addObject("sanPhamId", id);
        return mav;
    }
    // Trang quản lý danh mục
    @GetMapping("/danh-muc")
    public ModelAndView danhmuc() {
        return new ModelAndView("admin/adminWeb/danhmuc");
    }
    // Trang quản lý thương hiệu
    @GetMapping("/thuong-hieu")
    public ModelAndView thuonghieu() {
        return new ModelAndView("admin/adminWeb/thuonghieu");
    }
    // Trang quản lý chất liệu đế
    @GetMapping("/chat-lieu-de")
    public ModelAndView chatlieude() {
        return new ModelAndView("admin/adminWeb/chatlieude");
    }
    // Trang quản lý chất liệu vải
    @GetMapping("/chat-lieu-vai")
    public ModelAndView chatlieuvai() {
        return new ModelAndView("admin/adminWeb/chatlieuvai");
    }
    // Trang quản lý chất màu sắc
    @GetMapping("/mau-sac")
    public ModelAndView mausac() {
        return new ModelAndView("admin/adminWeb/mausac");
    }
    // Trang quản lý chất kích cỡ
    @GetMapping("/kich-co")
    public ModelAndView kichco() {
        return new ModelAndView("admin/adminWeb/kichco");
    }
    @GetMapping("/xuat-xu")
    public ModelAndView xuatxu() {
        return new ModelAndView("admin/adminWeb/xuatxu");
    }

}