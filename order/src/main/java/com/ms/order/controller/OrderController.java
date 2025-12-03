package com.ms.order.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/orders")
public class OrderController {

    @GetMapping("/{id}")
    public ResponseEntity<?> getOrder(
            @PathVariable String id,
            @RequestAttribute(value = "X-User-Id", required = false) String userId) {

        Map<String, Object> order = new HashMap<>();
        order.put("id", id);
        order.put("userId", userId);
        order.put("product", "HP 22f 21.5'' IPS LED Full HD Monitor (Black)");
        order.put("quantity", 2);
        order.put("total", 2700);
        return ResponseEntity.ok(order);
    }
}
