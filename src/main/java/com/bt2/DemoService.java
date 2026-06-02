package com.bt2;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class DemoService {

    private static final Logger logger = LoggerFactory.getLogger(DemoService.class);

    /**
     * Kiểm tra mã giảm giá và áp dụng
     * @param code Mã giảm giá
     * @param userId ID của người dùng
     */
    public void applyDiscountCode(String code, String userId) {
        if (code.equals("VIP")) {
            // Thành công -> INFO
            logger.info("Áp dụng thành công cho user: {}", userId);
        } else if (code.equals("EXPIRED")) {
            // Người dùng nhập sai mã/mã hết hạn -> WARN
            logger.warn("Mã giảm giá đã hết hạn: {}", code);
        } else {
            // Lỗi chết logic/database -> ERROR
            logger.error("Lỗi mất kết nối DB khi check mã: {}", code);
        }
    }
}

