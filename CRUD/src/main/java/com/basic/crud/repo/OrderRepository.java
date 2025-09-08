package com.basic.crud.repo;




import com.basic.crud.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByUsernameOrderByPurchaseDateDesc(String username);
}
