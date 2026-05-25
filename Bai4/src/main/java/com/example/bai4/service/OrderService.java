package com.example.bai4.service;

import com.example.bai4.model.dto.OrderCreateDTO;
import com.example.bai4.model.entity.Order;
import com.example.bai4.repository.OrderRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class OrderService {
    @Autowired
    private OrderRepository orderRepository;

    public Order create(OrderCreateDTO orderCreateDTO) {
        log.info("Yêu cầu tạo đơn hàng với totalAmount {}", orderCreateDTO.getTotalAmount());
        Order order = Order.builder()
                .totalAmount(orderCreateDTO.getTotalAmount())
                .discountAmount(0D)
                .finalAmount(orderCreateDTO.getTotalAmount())
                .build();
        Order savedOrder = orderRepository.save(order);
        log.info("Tạo đơn hàng id {} thành công", savedOrder.getId());
        return savedOrder;
    }
}
