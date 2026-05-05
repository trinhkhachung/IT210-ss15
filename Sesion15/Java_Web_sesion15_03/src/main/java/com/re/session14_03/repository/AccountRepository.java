package com.re.session14_03.repository;

import com.re.session14_03.model.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AccountRepository extends JpaRepository<Account, Long> {

    // Spring Data JPA sẽ tự động viết câu HQL: SELECT * FROM accounts WHERE name = ?
    // Dùng Optional để tránh lỗi NullPointerException nếu không tìm thấy người dùng
    Optional<Account> findByName(String name);

}