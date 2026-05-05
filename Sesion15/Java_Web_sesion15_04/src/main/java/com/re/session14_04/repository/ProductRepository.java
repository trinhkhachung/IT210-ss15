package com.re.session14_04.repository;

import com.re.session14_04.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    // 1. Phải có @Modifying để cho phép ghi dữ liệu.
    // 2. Lệnh HQL xử lý tính toán trực tiếp: price = price - (price * discount / 100)
    // 3. Hàm trả về kiểu 'int' chính là số lượng dòng đã được update thành công dưới DB.
    @Modifying
    @Query("UPDATE Product p SET p.price = p.price - (p.price * :discount / 100.0) " +
            "WHERE p.category = :categoryName AND p.status = 'ACTIVE'")
    int applyDiscountForActiveProducts(
            @Param("categoryName") String categoryName,
            @Param("discount") Double discountPercentage
    );
}