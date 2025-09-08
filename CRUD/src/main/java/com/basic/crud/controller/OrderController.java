package com.basic.crud.controller;


import com.basic.crud.entity.Order;
import com.basic.crud.service.OrderService;
import jakarta.validation.*;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;


import java.security.Principal;
import java.time.*;
import java.util.*;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderService service;
    public OrderController(OrderService service){ this.service = service; }

    @PostMapping
    public ResponseEntity<?> createOrder(@Valid @RequestBody Order order, Principal principal) {
        String username = principal.getName();
        order.setUsername(username);

        // Validate date (no past dates, no Sundays)
        LocalDate today = LocalDate.now();
        if(order.getPurchaseDate().isBefore(today) || order.getPurchaseDate().getDayOfWeek() == DayOfWeek.SUNDAY){
            return ResponseEntity.badRequest().body("Invalid purchase date");
        }

        Order saved = service.save(order);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @GetMapping
    public List<Order> getOrders(Principal principal){
        return service.findByUser(principal.getName());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getOrder(@PathVariable Long id, Principal principal){
        return service.findByIdAndUser(id, principal.getName())
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteOrder(@PathVariable Long id, Principal principal){
        Optional<Order> o = service.findByIdAndUser(id, principal.getName());
        if(o.isPresent()){
            service.delete(o.get());
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}

