package com.example.supermarket.Repository;

import com.example.supermarket.Entity.Sale;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SaleRepository  extends JpaRepository<Sale,Long> {
}
