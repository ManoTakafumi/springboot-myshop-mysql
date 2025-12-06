package com.example.myshop1103.service;


import com.example.myshop1103.entity.Product;
import com.example.myshop1103.repository.ProductRepository;
import org.springframework.stereotype.Service;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    //商品一覧取得
    public Iterable<Product> getAll() {
        return productRepository.findAll();
    }

    //カート追加前の在庫チェック
    public Product checkStock(Integer id, int quantity) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("商品が存在しません。"));

        if (product.getStock() < quantity) {
            throw new RuntimeException("在庫が足りません");
        }

        return product;
    }

    //在庫減少
    public void reduceStock(Integer id, int quantity) {
        Product product = productRepository.findById(id)
                .orElseThrow();

        if (product.getStock() < quantity) {
            throw new RuntimeException("在庫が足りません");
        }

        product.setStock(product.getStock() - quantity);
        productRepository.save(product);
    }
}
