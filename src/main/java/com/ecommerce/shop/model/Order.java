package com.ecommerce.shop.model;

import jakarta.persistence.*;

@Entity
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long productId;

    private String buyerName;   // 👈 New: Name of buyer

    private String department;  // 👈 New: Department

    private int quantity;

    // Getters and setters
    public Long getId() { return id; }

    public void setId(Long id) { this.id = id; }

    public Long getProductId() { return productId; }

    public void setProductId(Long productId) { this.productId = productId; }

    public String getBuyerName() { return buyerName; }

    public void setBuyerName(String buyerName) { this.buyerName = buyerName; }

    public String getDepartment() { return department; }

    public void setDepartment(String department) { this.department = department; }

    public int getQuantity() { return quantity; }

    public void setQuantity(int quantity) { this.quantity = quantity; }
}
