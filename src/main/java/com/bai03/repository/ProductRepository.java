package com.bai03.repository;

import com.bai03.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    Optional<Product> findBySku(String sku);

    List<Product> findByQuantityLessThan(Long quantity);

    @Modifying
    @Transactional
    @Query("""
           update Product p
           set p.quantity = p.quantity - :quantity
           where p.sku = :sku
           """)
    int exportStock(
            @Param("sku") String sku,
            @Param("quantity") Long quantity
    );
}

