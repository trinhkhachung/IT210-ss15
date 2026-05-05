package com.re.session14_03.service;

import com.re.session14_03.model.Account;
import com.re.session14_03.repository.AccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AccountService {

    private final AccountRepository accountRepository;

    // ==========================================
    // 1. CHỨC NĂNG CHUYỂN TIỀN (Tìm bằng Tên)
    // ==========================================
    @Transactional(rollbackFor = Exception.class)
    public void bankingMoney(String senderName, String receiveName, Double amount) {

        // Lấy thông tin người gửi & người nhận, nếu không có thì báo lỗi chặn luôn
        Account sender = accountRepository.findByName(senderName)
                .orElseThrow(() -> new RuntimeException("Tên người gửi không tồn tại!"));

        Account receive = accountRepository.findByName(receiveName)
                .orElseThrow(() -> new RuntimeException("Tên người nhận không tồn tại!"));

        // Kiểm tra số dư
        if (sender.getBalance() < amount) {
            throw new RuntimeException("Không đủ số dư để chuyển tiền!");
        }

        // Thực hiện trừ tiền - cộng tiền
        sender.setBalance(sender.getBalance() - amount);
        receive.setBalance(receive.getBalance() + amount);

        // Lưu xuống Database
        accountRepository.save(sender);
        accountRepository.save(receive);
    }

    // ==========================================
    // 2. CHỨC NĂNG NẠP TIỀN (Tìm bằng ID)
    // ==========================================
    @Transactional(rollbackFor = Exception.class)
    public void rechargeMoney(Long receiveId, Double amount) {

        Account receive = accountRepository.findById(receiveId)
                .orElseThrow(() -> new RuntimeException("ID Tài khoản không tồn tại!"));

        receive.setBalance(receive.getBalance() + amount);
        accountRepository.save(receive);
    }
}