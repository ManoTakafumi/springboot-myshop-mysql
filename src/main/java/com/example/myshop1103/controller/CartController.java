package com.example.myshop1103.controller;

import com.example.myshop1103.entity.Product;
import com.example.myshop1103.model.CartItem;
import com.example.myshop1103.repository.ProductRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
public class CartController {

    private final ProductRepository productRepository;

    public CartController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    //カートに追加
    @PostMapping("/cart/add")
    public String addToCart(
            @RequestParam("productId") Integer productId,
            HttpSession session,
            Model model
    ) {

        //商品をDBから取得
        Product product = productRepository.findById(productId)
                .orElse(null);

        if (product == null) {
            model.addAttribute("error", "商品が存在しません。");
            return "error";
        }

        //在庫チェック
        if (product.getStock() <= 0) {
            model.addAttribute("error", "在庫切れです。");
            return "error";
        }

        //カート取得
        List<CartItem> cart = (List<CartItem>) session.getAttribute("cart");
        if (cart == null) {
            cart = new ArrayList<>();
        }

        boolean found = false;

        for (CartItem item : cart) {
            if (item.getProductId().equals(productId)) {
                //在庫以上は追加できない
                if (item.getQuantity() + 1 > product.getStock()) {
                    model.addAttribute("error", "在庫数を超えています。");
                }
                item.setQuantity(item.getQuantity() + 1);
                found = true;
                break;
            }
        }

        if (!found) {
            cart.add(new CartItem(
                    product.getId(),
                    product.getName(),
                    product.getDescription(),
                    product.getPrice(),
                    product.getImage(),
                    1
            ));
        }

        //セッションへ保存
        session.setAttribute("cart", cart);

        return "redirect:/cart";
    }

    //カートから削除
    @PostMapping("/cart/remove")
    public String removeFromCart(@RequestParam("productId") Integer productId, HttpSession session) {
        List<CartItem> cart = (List<CartItem>) session.getAttribute("cart");
        if (cart != null) {
            cart.removeIf(item -> item.getProductId().equals(productId));
            session.setAttribute("cart", cart);
        }
        return "redirect:/cart";
    }

    //数量変更
    @PostMapping("/cart/update")
    public String updateQuantity(
            @RequestParam("productId") Integer productId,
            @RequestParam("quantity") int quantity,
            HttpSession session,
            Model model
    ) {
        List<CartItem> cart = (List<CartItem>) session.getAttribute("cart");

        if (cart == null) return "redirect:/cart";

        //在庫
        Product product = productRepository.findById(productId).orElse(null);
        if (product == null) {
            model.addAttribute("error", "商品が存在しません。");
            return "error";
        }

        for (CartItem item : cart) {
            if (item.getProductId().equals(productId)) {

                if (quantity > product.getStock()) {
                    model.addAttribute("error", "在庫数を超えています。");
                    return "error";
                }

                item.setQuantity(quantity);
                break;
            }
        }

        session.setAttribute("cart", cart);

        return "redirect:/cart";
    }

    @GetMapping("/cart")
    public String viewCart(HttpSession session, Model model) {
        List<CartItem> cart = (List<CartItem>) session.getAttribute("cart");
        model.addAttribute("cart", cart);

        //合計金額
        int total = 0;
        if (cart != null) {
            for (CartItem i : cart) {
                total += i.getPrice() * i.getQuantity();
            }
        }
        model.addAttribute("total", total);

        return "cart";
    }
}
