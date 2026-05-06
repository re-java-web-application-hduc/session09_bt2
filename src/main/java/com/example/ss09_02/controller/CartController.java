package com.example.ss09_02.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.List;

@Controller
public class CartController {
//    // api 1: khách hàng bấm nút thêm giỏ hàng
//    @PostMapping("/add-to-cart")
//    public String addToCart(
//            @RequestParam("productId") String productId,
//            HttpServletRequest request
//    ){
//        // lấy giỏ hàng từ request, nếu chưa có thì tạo mới
//        List<String> cart = (List<String>) request.getAttribute("myCart");
//        if(cart == null){
//            cart = new ArrayList<>();
//        }
//        cart.add(productId);
//        // lưu vào reqquest (sai)
//        request.setAttribute("myCart",cart);
//        // redirect sẽ mất request
//        return "redirect:/checkout";
//    }
//
//
//    // api 2 trang checkout
//    @GetMapping("/checkout")
//    public String viewCheckout(HttpServletRequest request, Model model){
//        List<String> cart = (List<String>) request.getAttribute("myCart");
//        if(cart == null || cart.isEmpty()){
//            model.addAttribute("message","Giỏ hàng đang trống");
//        }else{
//            model.addAttribute("message","Bạn có"+cart.size()+" sản phẩm");
//        }
//        return "checkout-page";
//    }


    // sửa lỗi dùng HttpSeesion
    // Api 1: thêm giỏ hàng
    @PostMapping("/add-to-cart")
    public String addToCart(@RequestParam("productId") String productId, HttpSession session){
        // lấy cart thừ session
        List<String> cart = (List<String>) session.getAttribute("myCart");
        if(cart == null){
            cart = new ArrayList<>();
        }
        cart.add(productId);
        // lưu vào session
        session.setAttribute("myCart",cart);
        return "redirect:/checkout";
    }
    // Api 2: checkout
    @GetMapping("/checkout")
    public String viewCheckout(HttpSession session, Model model){
        List<String> cart = (List<String>) session.getAttribute("myCart");
        if(cart == null || cart.isEmpty()){
            model.addAttribute("message","Giỏ hàng của bạn đang trống");
        }else{
            model.addAttribute("message","Bạn có "+cart.size()+" sản phẩm");
        }
        return "checkout-page";
    }



//     Phần 1 – Vì sao if (guestName == null) vô dụng?
//
//    Nhìn vào khai báo tham số:
//
//    @GetMapping("/home")
//    public String homePage(@CookieValue("guest_name") String guestName, Model model)
// Vấn đề nằm ở đây:
//
//    Mặc định của @CookieValue là:
//
//    required = true
//    Nghĩa là:
//             Nếu cookie guest_name không tồn tại
//→ Spring ném exception ngay lập tức
//    MissingRequestCookieException
// Kết quả:
//    Request bị chặn từ vòng gửi xe
// Method homePage() không được gọi
// Code bên trong (kể cả if (guestName == null)) KHÔNG BAO GIỜ chạy
// Hiểu đơn giản:
//
//    Luồng thực tế:
//
//    Request → kiểm tra cookie → KHÔNG có →  Exception → 400
//             Không vào method
//
// Vì vậy:
//
//            if (guestName == null)
//
//            = viết cho vui thôi, không bao giờ tới được


//     Cách 1 (chuẩn nhất – dùng defaultValue)
//    @GetMapping("/home")
//    public String homePage(
//            @CookieValue(value = "guest_name", defaultValue = "Khách lạ") String guestName,
//            Model model) {
//
//        model.addAttribute("msg", "Chào mừng " + guestName);
//
//        return "home-page";
//    }

//  Cách 2 (cho phép null)
    @GetMapping("/home")
    public String homePage(
            @CookieValue(value = "guest_name", required = false) String guestName,
            Model model) {

        if (guestName == null) {
            model.addAttribute("msg", "Chào khách lạ!");
        } else {
            model.addAttribute("msg", "Chào mừng " + guestName + " trở lại!");
        }

        return "home-page";
    }
}

