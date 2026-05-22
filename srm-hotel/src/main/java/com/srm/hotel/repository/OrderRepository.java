package com.srm.hotel.repository;

import com.srm.hotel.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    // Get orders by status for hotel dashboard
    List<Order> findByStatusOrderByOrderTimeDesc(String status);

    // Get all orders sorted by latest first
    List<Order> findAllByOrderByOrderTimeDesc();

    // Get pending orders count
    long countByStatus(String status);
}
