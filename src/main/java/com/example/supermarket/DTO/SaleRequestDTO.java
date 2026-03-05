package com.example.supermarket.DTO;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class SaleRequestDTO {

    private Long productId;
    private int quantity;
    private int customerAge;

}
