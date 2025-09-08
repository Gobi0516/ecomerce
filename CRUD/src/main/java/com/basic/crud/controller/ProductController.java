package com.basic.crud.controller;

import com.basic.crud.entity.Product;
import com.basic.crud.repo.ProductRepository;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    private final ProductRepository productRepo;
    public ProductController(ProductRepository productRepo){ this.productRepo = productRepo; }

    @GetMapping
    public List<Product> getAll(){ return productRepo.findAll(); }

    @PostMapping
    public Product addProduct(@RequestBody Product product){
        return productRepo.save(product);
    }
}
