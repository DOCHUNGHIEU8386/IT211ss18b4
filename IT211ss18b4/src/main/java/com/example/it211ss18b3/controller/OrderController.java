package com.example.it211ss18b3.controller;

import com.example.it211ss18b3.dto.CreateOrderRequest;
import com.example.it211ss18b3.entity.Order;
import com.example.it211ss18b3.service.OrderService;

import lombok.RequiredArgsConstructor;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    @PreAuthorize("hasRole('USER')")
    public Order createOrder(
            @RequestBody CreateOrderRequest request) {

        return orderService.createOrder(request);
    }

    @GetMapping("/my")
    @PreAuthorize("hasRole('USER')")
    public List<Order> myOrders() {

        return orderService.myOrders();
    }

    @GetMapping
    @PreAuthorize(
            "hasAnyRole('STAFF','ADMIN')"
    )
    public List<Order> allOrders() {

        return orderService.getAllOrders();
    }

    @PutMapping("/{id}/status")
    @PreAuthorize("hasRole('STAFF')")
    public Order updateStatus(
            @PathVariable Long id,
            @RequestParam String status) {

        return orderService
                .updateStatus(id, status);
    }
}