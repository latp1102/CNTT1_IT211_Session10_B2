package org.example.session10_b2.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.session10_b2.model.dto.CreateOrderRequest;
import org.example.session10_b2.model.entity.Order;
import org.example.session10_b2.model.entity.User;
import org.example.session10_b2.repository.OrderRepository;
import org.example.session10_b2.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private OrderRepository orderRepository;
    public Order createOrder(CreateOrderRequest createOrderRequest) {
        User user =userRepository.findById(createOrderRequest.getUserId()).orElseThrow(() -> {
            log.warn("ko tìm thấy userId={}", createOrderRequest.getUserId());
            return new RuntimeException("ko tìm thấy người dùng");
        });
        Order order = new Order();
        order.setUser(user);
        order.setTotalAmount(createOrderRequest.getTotalAmount());
        order.setStatus("pending");
        return orderRepository.save(order);
    }
}
