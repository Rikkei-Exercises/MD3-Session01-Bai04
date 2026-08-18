package com.example.productmanagement;

import org.springframework.stereotype.Service;

import java.util.ArrayList;


@Service
public class ProductService {
    private final ArrayList<Product> products = new ArrayList<>();
    Product product = new Product(1,  "Laptop Dell", 1500.0);
    Product product2 = new Product(2, "Iphone 15", 999.0);
    Product product3 = new Product(3, "Tai nghe sony", 199.0);

    public ProductService() {
        products.add(product);
        products.add(product2);
        products.add(product3);
    }

    public ArrayList<Product>  getAllProduct() {
        return products;
    }


}
