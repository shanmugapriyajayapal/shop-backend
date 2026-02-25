package com.yourproject.repository;

import com.yourproject.model.UserOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserOrderRepository extends JpaRepository<UserOrder, Long> {
    // JpaRepository provides all basic CRUD methods
}

