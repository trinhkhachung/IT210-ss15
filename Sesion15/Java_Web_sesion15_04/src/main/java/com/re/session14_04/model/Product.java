package com.re.session14_04.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "products")
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", nullable = false)
    private String name; // Tên sản phẩm (VD: iPhone 15 Pro Max)

    @Column(name = "category")
    private String category; // Danh mục (VD: Laptop, Điện thoại)

    @Column(name = "price")
    private Double price; // Giá bán hiện tại

    @Column(name = "stock_quantity")
    private Integer stockQuantity; // Số lượng hàng còn trong kho

    // Nếu bạn cần làm tính năng Black Friday (chỉ giảm giá hàng đang bán):
    @Column(name = "status")
    private String status; // Trạng thái: ACTIVE (Đang bán) hoặc INACTIVE (Ngừng kinh doanh)
}