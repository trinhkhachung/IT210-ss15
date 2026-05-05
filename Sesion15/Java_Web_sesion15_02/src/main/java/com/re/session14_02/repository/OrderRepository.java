package com.re.session14_02.repository;

import jakarta.transaction.Transactional;
import org.springframework.core.annotation.Order;
import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
    // Bắt buộc phải có để cấp phép UPDATE/DELETE
    @Modifying
    // Mở giao dịch để lưu xuống CSDL
    @Transactional
    @Query("UPDATE Order o SET o.status = 'CANCELLED' WHERE o.id = :orderId")

    //Đổi kiểu trả về từ void -> int để biết có bao nhiêu dòng đã bị sửa
    int cancelFraudulentOrder(@Param("orderId") Long orderId);
}