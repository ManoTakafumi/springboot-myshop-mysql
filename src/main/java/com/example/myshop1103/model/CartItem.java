package com.example.myshop1103.model;

public class CartItem {
    private Integer productId;
    private String name;
    private String description;
    private int price;
    private String image;
    private int quantity;

    public CartItem(Integer productId, String name, String description, int price, String image, int quantity) {
        this.productId = productId;
        this.name = name;
        this.description = description;
        this.price = price;
        this.image = image;
        this.quantity = quantity;
    }

    //getter
    public Integer getProductId() { return productId; }
    public void setProductId(Integer productId) { this.productId = productId; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public int getPrice() { return price; }
    public String getImage() { return image; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) {
        this.quantity = Math.max(1, quantity); //0以下にならない
    }
}
