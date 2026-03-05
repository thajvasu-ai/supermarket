package com.example.supermarket.Controller;

import com.example.supermarket.DTO.SaleRequestDTO;
import com.example.supermarket.DTO.SaleResponseDTO;
import com.example.supermarket.Entity.LiquorProduct;
import com.example.supermarket.Entity.Sale;
import com.example.supermarket.Services.LiquorService;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;

@RestController
public class smControl {

    private final LiquorService liquorService;

    public smControl(LiquorService liquorService) {
        this.liquorService = liquorService;
    }

    @PostMapping("/sale")
    public SaleResponseDTO sale(@RequestBody SaleRequestDTO request) {
        return liquorService.processSale(request);
    }

    @GetMapping("/products")
    public Page<LiquorProduct> getProducts(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {
        return liquorService.getAllProducts(page, size);
    }

    @GetMapping("/sales")
    public Page<Sale> getSales(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {
        return liquorService.getAllSales(page, size);
    }
}
