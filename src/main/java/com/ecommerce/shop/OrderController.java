package com.ecommerce.shop;

import com.ecommerce.shop.model.Order;
import com.ecommerce.shop.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
@CrossOrigin(origins = "http://localhost:5173")
public class OrderController {

    @Autowired
    private OrderRepository orderRepository;

    // ✅ POST: Save a new order
    @PostMapping
    public ResponseEntity<String> placeOrder(@RequestBody Order order) {
        orderRepository.save(order);
        return ResponseEntity.ok("Order placed successfully!");
    }

    // ✅ GET: Return all orders
    @GetMapping
    public ResponseEntity<List<Order>> getAllOrders() {
        List<Order> orders = orderRepository.findAll();
        return ResponseEntity.ok(orders);
    }

    // ✅ TEST: Check if GET is working
    @GetMapping("/test")
    public ResponseEntity<String> testGetEndpoint() {
        return ResponseEntity.ok("✅ GET endpoint is working fine!");
    }
}
