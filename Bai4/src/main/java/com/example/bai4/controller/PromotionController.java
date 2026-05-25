package com.example.bai4.controller;

import com.example.bai4.model.dto.ApplyPromotionDTO;
import com.example.bai4.model.dto.PromotionCreateDTO;
import com.example.bai4.service.PromotionService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/promo")
public class PromotionController {
    @Autowired
    private PromotionService promotionService;

    @PostMapping
    public ResponseEntity<?> createPromotion(@Valid @RequestBody PromotionCreateDTO promotionCreateDTO) {
        return new ResponseEntity<>(promotionService.create(promotionCreateDTO), HttpStatus.CREATED);
    }

    @PostMapping("/apply")
    public ResponseEntity<?> applyPromotion(@Valid @RequestBody ApplyPromotionDTO applyPromotionDTO) {
        return new ResponseEntity<>(promotionService.apply(applyPromotionDTO), HttpStatus.OK);
    }
}
