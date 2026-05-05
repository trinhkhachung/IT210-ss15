package com.re.session14_04.service;

import com.re.session14_04.repository.ProductRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    @Transactional(rollbackFor = Exception.class)
    public String applyBlackFridayDiscount(String categoryName, Double discountPercentage) {

        if (discountPercentage == null || discountPercentage < 0 || discountPercentage > 100) {
            // Ném Exception sẽ tự động kích hoạt Rollback, chặn mọi rủi ro
            throw new IllegalArgumentException("Lỗi: Phần trăm giảm giá không hợp lệ. Vui lòng nhập số từ 0 đến 100!");
        }

        // updatedCount sẽ chứa số lượng sản phẩm thực tế được giảm giá
        int updatedCount = productRepository.applyDiscountForActiveProducts(categoryName, discountPercentage);

        if (updatedCount == 0) {
            // Thay vì báo "Cập nhật 0 sản phẩm", ta báo lỗi chính xác theo yêu cầu
            throw new RuntimeException("Không tìm thấy sản phẩm nào để cập nhật");
        }

        return "Black Friday: Đã cập nhật giảm giá thành công cho " + updatedCount + " sản phẩm!";
    }
}