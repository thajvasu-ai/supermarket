package com.example.supermarket.Services;

import com.example.supermarket.DTO.SaleRequestDTO;
import com.example.supermarket.DTO.SaleResponseDTO;
import com.example.supermarket.Entity.LiquorProduct;
import com.example.supermarket.Entity.Sale;
import com.example.supermarket.Repository.LiquorRepository;
import com.example.supermarket.Repository.SaleRepository;
import lombok.Builder;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import org.springframework.data.domain.Pageable;
import java.time.LocalDateTime;

@Service
@Builder
public class LiquorService {

    private final LiquorRepository liquorRepository;
    private final SaleRepository saleRepository;

    private static final double GST = 0.18;
    private static final double DISCOUNT_PERCENT = 0.05;

    public LiquorService(LiquorRepository liquorRepository, SaleRepository saleRepository) {
        this.liquorRepository = liquorRepository;
        this.saleRepository = saleRepository;
    }

    public SaleResponseDTO processSale(SaleRequestDTO request) {

        if (request.getCustomerAge() < 21) {
            throw new RuntimeException("Customer must be 21+ to purchase liquor");
        }

        LiquorProduct product = liquorRepository.findById(request.getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found"));

        if (product.getStock() < request.getQuantity()) {
            throw new RuntimeException("Insufficient stock");
        }

        double subtotal = product.getPrice() * request.getQuantity();
        double tax = subtotal * GST;
        double discount = subtotal > 5000 ? subtotal * DISCOUNT_PERCENT : 0;
        double finalAmount = subtotal + tax - discount;

        product.setStock(product.getStock() - request.getQuantity());
        liquorRepository.save(product);

        Sale sale = Sale.builder()
                .productName(product.getName())
                .quantity(request.getQuantity())
                .subtotal(subtotal)
                .tax(tax)
                .discount(discount)
                .finalAmount(finalAmount)
                .customerAge(request.getCustomerAge())
                .saleTime(LocalDateTime.now().toString())
                .build();

        saleRepository.save(sale);

        return SaleResponseDTO.builder()
                .productName(product.getName())
                .subtotal(subtotal)
                .tax(tax)
                .discount(discount)
                .finalAmount(finalAmount)
                .build();
    }

    // 🔥 Pagination for Products
    public Page<LiquorProduct> getAllProducts(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("name").ascending());
        return liquorRepository.findAll(pageable);
    }

    // 🔥 Pagination for Sales
    public Page<Sale> getAllSales(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("saleTime").descending());
        return saleRepository.findAll(pageable);
    }
}
