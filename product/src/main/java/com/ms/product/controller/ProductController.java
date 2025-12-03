package com.ms.product.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

    @GetMapping("/{id}")
    public ResponseEntity<?> getProduct(@PathVariable String id) {
        Map<String, Object> product = new HashMap<>();
        product.put("id", id);
        product.put("name", "HP 22f 21.5\" IPS LED Full HD Monitor (Black)");
        product.put("Warranty", "03 years warranty");
        product.put("price", 1350);
        return ResponseEntity.ok().body(product);
    }
}
