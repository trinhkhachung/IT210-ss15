package com.re.sesion14_01.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    // Tìm sản phẩm:
    // 1. Cùng danh mục (Category)
    // 2. Giá <= Mức giá khách nhập (PriceLessThanEqual)
    // 3. Tồn kho > Mức tồn kho tối thiểu (StockQuantityGreaterThan)
    @Query("SELECT p FROM Product p WHERE p.category = :cate AND p.price <= :maxPrice AND p.stockQuantity > :minStock")
    List<Product> findValidProducts(
            @Param("cate") String category,
            @Param("maxPrice") Double maxPrice,
            @Param("minStock") Integer minStock
    );

}
