package com.example.supermarket.Entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name="t_liquor_product")
public class LiquorProduct {

    @Id
    @Column(name="id",nullable = false)
    private Long id;

    @Column(name="name",nullable = false)
    private String name;
    @Column(name="brand",nullable = false)
    private String brand;
    @Column(name="price",nullable = false)
    private double price;
    @Column(name="stock",nullable = false)
    private int stock;
    @Column(name="alcoholPercentage",nullable = true)
    private double alcoholPercentage;



}
