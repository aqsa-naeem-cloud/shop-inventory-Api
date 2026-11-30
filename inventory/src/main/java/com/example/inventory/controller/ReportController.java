package com.example.inventory.controller;

import com.example.inventory.dto.StockValueResponse;
import com.example.inventory.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/reports")
@RequiredArgsConstructor
public class ReportController {

    private final ProductService productService;

    @GetMapping("/stock-value")
    public ResponseEntity<StockValueResponse> getStockValue() {
        return ResponseEntity.ok(productService.getTotalStockValue());
    }
}

