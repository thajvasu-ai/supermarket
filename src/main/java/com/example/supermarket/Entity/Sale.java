package com.example.supermarket.Entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name="t_sale")
public class Sale {

    @Id
    @Column(name="sale_id",nullable = false)
    private Long saleId;

    @Column(name="product_name",nullable = false)
    private String productName;
    @Column(name="quantity",nullable = false)
    private int quantity;
    @Column(name="sub_total",nullable = false)
    private double subtotal;
    @Column(name="tax",nullable = false)
    private double tax;
    @Column(name="discount",nullable = false)
    private double discount;
    @Column(name="finalAmount",nullable = false)
    private double finalAmount;
    @Column(name="customerAge",nullable = false)
    private int customerAge;
    @Column(name="saleTime",nullable = false)
    private String saleTime;
}
