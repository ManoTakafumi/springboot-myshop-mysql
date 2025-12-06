package com.example.myshop1103.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import java.security.Principal;

@Controller
public class HomeController {

    @GetMapping("/home")
    public String home(Model model, Principal principal) {
        //ログイン中のユーザー名を取得
//        String username = principal != null ? principal.getName() : "ゲスト";
//        model.addAttribute("username", username);
        model.addAttribute("recommendedProducts", new String[][] {
                {"猫用ベッド", "2980円", "/images/bed.jpg"},
                {"キャットフード", "1980円", "/images/food.jpg"},
                {"おもちゃセット", "1200円", "/images/toy.jpg"}
        });
        return "home";
    }

    @GetMapping("/about")
    public String about() {
        return "about";
    }

    @GetMapping("/contact")
    public String contact() {
        return "contact";
    }
}
