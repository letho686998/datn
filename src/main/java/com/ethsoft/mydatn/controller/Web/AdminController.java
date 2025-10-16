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
    @GetMapping("/de-giay")
    public ModelAndView degiay() {
        return new ModelAndView("admin/adminWeb/degiay");
    }
    // Trang quản lý chất liệu vải
    @GetMapping("/chat-lieu")
    public ModelAndView chatlieu() {
        return new ModelAndView("admin/adminWeb/chatlieu");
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
    @GetMapping("/san-pham/them-san-pham")
    public ModelAndView themsanpham() {
        return new ModelAndView("admin/adminWeb/themsanpham");
    }
}