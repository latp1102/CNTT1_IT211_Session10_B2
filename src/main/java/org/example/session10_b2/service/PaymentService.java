package org.example.session10_b2.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.session10_b2.model.dto.PaymentRequest;
import org.example.session10_b2.model.entity.Order;
import org.example.session10_b2.model.entity.UserAccount;
import org.example.session10_b2.repository.OrderRepository;
import org.example.session10_b2.repository.UserAccountRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class PaymentService {
    private final OrderRepository orderRepository;
    private final UserAccountRepository accountRepository;
    @Transactional
    public void pay(PaymentRequest request) {
        try {
            Long userId = Long.valueOf(request.getUserId());
            if (request.getAmount().equals(9999.0)) {
                throw new RuntimeException("mất kết nối DB");
            }
            Order order = orderRepository.findById(request.getOrderId()).orElseThrow(() -> {
                log.warn("Không tìm thấy Order id={}", request.getOrderId());
                return new RuntimeException("ko tìm thấy order");
            });
            if (!order.getUser().getId().equals(userId)) {
                log.warn("user {} cố thanh toán Order {} không thuộc sở hữu", request.getUserId(), request.getOrderId());
                throw new RuntimeException("Đơn hàng không thuộc về người dùng");
            }
            if ("PAID".equals(order.getStatus())) {
                log.warn("đon hàng {} đã thanh toán trước đó", order.getId());
                throw new RuntimeException("đơn hàng đã đc thanh toán");
            }
            UserAccount account = accountRepository.findByUser_Id(userId).orElseThrow(() -> {
                log.warn("Không tìm thấy tài khoản userId={}", request.getUserId());
                return new RuntimeException("Tài khoản không tồn tại");
            });

            if (account.getBalance() < request.getAmount()) {
                log.warn("Số dư không đủ userId={}, balance={}, amount={}", request.getUserId(), account.getBalance(), request.getAmount());
                throw new RuntimeException("Số dư không đủ");
            }
            account.setBalance(account.getBalance() - request.getAmount());
            order.setStatus("PAID");
            accountRepository.save(account);
            orderRepository.save(order);
            log.info("Thanh toán thành công orderId={}, userId={}, amount={}", order.getId(), request.getUserId(), request.getAmount());
        } catch (Exception e) {
            log.error("Lỗi hệ thống khi thanh toán orderId={}", request.getOrderId(), e);
            throw e;
        }
    }
}
