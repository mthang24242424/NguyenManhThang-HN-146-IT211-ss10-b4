package com.example.bai4.service;

import com.example.bai4.exception.BusinessException;
import com.example.bai4.model.dto.ApplyPromotionDTO;
import com.example.bai4.model.dto.PromotionCreateDTO;
import com.example.bai4.model.entity.Order;
import com.example.bai4.model.entity.Promotion;
import com.example.bai4.repository.OrderRepository;
import com.example.bai4.repository.PromotionRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Slf4j
public class PromotionService {
    @Autowired
    private PromotionRepository promotionRepository;

    @Autowired
    private OrderRepository orderRepository;

    public Promotion create(PromotionCreateDTO promotionCreateDTO) {
        log.info("Yêu cầu tạo chương trình khuyến mãi code {}, discountPercent {}, isActive {}",
                promotionCreateDTO.getCode(), promotionCreateDTO.getDiscountPercent(), promotionCreateDTO.getIsActive());

        if (promotionRepository.existsByCode(promotionCreateDTO.getCode())) {
            throw new BusinessException("PROMO_INVALID", "Mã khuyến mãi đã tồn tại");
        }

        Promotion promotion = Promotion.builder()
                .code(promotionCreateDTO.getCode())
                .discountPercent(promotionCreateDTO.getDiscountPercent())
                .isActive(promotionCreateDTO.getIsActive())
                .build();
        Promotion savedPromotion = promotionRepository.save(promotion);
        log.info("Tạo chương trình khuyến mãi id {}, code {} thành công",
                savedPromotion.getId(), savedPromotion.getCode());
        return savedPromotion;
    }

    @Transactional
    public Order apply(ApplyPromotionDTO applyPromotionDTO) {
        log.info("Yêu cầu áp dụng mã khuyến mãi {} cho orderId {}",
                applyPromotionDTO.getPromoCode(), applyPromotionDTO.getOrderId());

        if ("EXPIRED".equals(applyPromotionDTO.getPromoCode())) {
            throw new BusinessException("PROMO_INVALID", "Mã khuyến mãi đã hết hạn hoặc bị vô hiệu hóa");
        }

        if ("CRASH".equals(applyPromotionDTO.getPromoCode())) {
            throw new NullPointerException("Simulated system crash");
        }

        Order order = orderRepository.findById(applyPromotionDTO.getOrderId())
                .orElseThrow(() -> new BusinessException("PROMO_INVALID", "Không tìm thấy đơn hàng"));

        Promotion promotion = promotionRepository.findByCode(applyPromotionDTO.getPromoCode())
                .orElseThrow(() -> new BusinessException("PROMO_INVALID", "Mã khuyến mãi không tồn tại"));

        if (!Boolean.TRUE.equals(promotion.getIsActive())) {
            throw new BusinessException("PROMO_INVALID", "Mã khuyến mãi đã hết hạn hoặc bị vô hiệu hóa");
        }

        Double discountAmount = order.getTotalAmount() * promotion.getDiscountPercent() / 100;
        Double finalAmount = order.getTotalAmount() - discountAmount;
        order.setDiscountAmount(discountAmount);
        order.setFinalAmount(finalAmount);
        Order savedOrder = orderRepository.save(order);

        log.info("Áp dụng mã khuyến mãi {} cho orderId {} thành công, discountAmount {}, finalAmount {}",
                promotion.getCode(), order.getId(), discountAmount, finalAmount);
        return savedOrder;
    }
}
