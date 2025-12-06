package com.example.myshop1103.controller;

import com.example.myshop1103.entity.Product;
import com.example.myshop1103.repository.ProductRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Comparator;
import java.util.List;

@Controller
public class ProductController {

    private final ProductRepository productRepository;

    public ProductController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @GetMapping("/products")
    public String products(
        @RequestParam(value = "category", required = false) String category,
        @RequestParam(value = "sort", required = false) String sort,
        Model model){

        List<Product> products;

        //カテゴリ
        if (category != null && !category.isEmpty()) {
            products = productRepository.findByCategory(category);
            model.addAttribute("categoryName", getCategoryDisplayName(category));
        } else {
            products = productRepository.findAll();
            model.addAttribute("categoryName", "商品一覧");
        }

        //ソート
        if (sort != null) {
            switch (sort) {
                case "price_asc":
                    products.sort(Comparator.comparing(Product::getPrice));
                    break;

                case "price_desc":
                    products.sort(Comparator.comparing(Product::getPrice).reversed());
                    break;

                case "name":
                    products.sort(Comparator.comparing(Product::getName));
                    break;
        }
    }


        model.addAttribute("productList", products);
        model.addAttribute("sort", sort);
        
        return "products";
    }

    private String getCategoryDisplayName(String category) {
        switch (category) {
            case "bed": return "ベッド";
            case "food": return "フード";
            case "toy": return "おもちゃ";
            case "care": return "ケア用品";
            default: return "商品一覧";
        }
    }
}
