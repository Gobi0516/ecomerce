package com.basic.crud.service;


import com.basic.crud.entity.Order;
import com.basic.crud.repo.OrderRepository;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class OrderService {
    private final OrderRepository repo;
    public OrderService(OrderRepository repo){ this.repo = repo; }

    public Order save(Order o){ return repo.save(o); }
    public List<Order> findByUser(String username){ return repo.findByUsernameOrderByPurchaseDateDesc(username); }
    public Optional<Order> findByIdAndUser(Long id, String username){
        return repo.findById(id).filter(o -> o.getUsername().equals(username));
    }
    public void delete(Order o){ repo.delete(o); }
}

