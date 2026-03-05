package com.example.supermarket.DTO;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class SaleResponseDTO {

    private String productName;
    private double subtotal;
    private double tax;
    private double discount;
    private double finalAmount;

}
