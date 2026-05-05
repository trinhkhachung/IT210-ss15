package com.re.session14_03.controller;

import com.re.session14_03.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService;

    // ==========================================
    // CÁC HÀM HIỂN THỊ GIAO DIỆN (GET)
    // ==========================================

    @GetMapping("/")
    public String home() {
        return "redirect:/banking"; // Mặc định vào trang chuyển tiền
    }

    @GetMapping("/banking")
    public String viewBanking() {
        return "bankingMoney"; // Trả về file bankingMoney.html
    }

    @GetMapping("/recharge")
    public String viewRecharge() {
        return "recharge"; // Trả về file recharge.html
    }

    @GetMapping("/result")
    public String viewResult() {
        return "result"; // Trả về file result.html để thông báo thành công/lỗi
    }

    // ==========================================
    // CÁC HÀM XỬ LÝ LOGIC (POST)
    // ==========================================

    @PostMapping("/banking")
    public String processBanking(
            @RequestParam(name = "senderName") String senderName,
            @RequestParam(name = "receiveName") String receiveName,
            @RequestParam(name = "amount") Double amount,
            RedirectAttributes redirectAttributes
    ) {
        try {
            // Gọi Service chuyển tiền
            accountService.bankingMoney(senderName, receiveName, amount);
            redirectAttributes.addFlashAttribute("message", "Chuyển tiền thành công!");
        } catch (Exception e) {
            // Bắt lỗi từ Service (như sai tên, không đủ tiền) và ném ra màn hình
            redirectAttributes.addFlashAttribute("error", "Lỗi: " + e.getMessage());
        }
        return "redirect:/result";
    }

    @PostMapping("/recharge")
    public String processRecharge(
            @RequestParam(name = "receiveId") Long receiveId,
            @RequestParam(name = "amount") Double amount,
            RedirectAttributes redirectAttributes
    ) {
        try {
            // Gọi Service nạp tiền
            accountService.rechargeMoney(receiveId, amount);
            redirectAttributes.addFlashAttribute("message", "Nạp tiền thành công!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Lỗi: " + e.getMessage());
        }
        return "redirect:/result";
    }
}