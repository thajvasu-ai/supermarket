package com.example.supermarket.Repository;

import com.example.supermarket.Entity.LiquorProduct;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;


@Repository
public interface LiquorRepository extends JpaRepository<LiquorProduct,Long> {

    // JPQL Query
    @Query("SELECT p FROM LiquorProduct p WHERE p.stock > 0")
    List<LiquorProduct> findAvailableProducts();

    // JPQL with Pagination
    @Query("SELECT p FROM LiquorProduct p")
    Page<LiquorProduct> findAllProducts(Pageable pageable);

    // Native SQL Query
    @Query(value = "SELECT * FROM liquor_product WHERE stock > 0", nativeQuery = true)
    List<LiquorProduct> findAvailableProductsNative();

}
