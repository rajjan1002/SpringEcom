package com.telusko.SpringEcom.repo;
// NEW FILE: com/telusko/SpringEcom/repo/OrderItemRepo.java


import com.telusko.SpringEcom.model.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

public interface OrderItemRepo extends JpaRepository<OrderItem, Integer> {

    @Modifying
    @Query("DELETE FROM OrderItem oi WHERE oi.product.id = :productId")
    void deleteByProductId(int productId);
}