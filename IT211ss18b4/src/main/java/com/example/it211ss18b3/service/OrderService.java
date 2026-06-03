package com.example.it211ss18b3.service;

import com.example.it211ss18b3.dto.CreateOrderRequest;
import com.example.it211ss18b3.dto.OrderItemRequest;
import com.example.it211ss18b3.entity.*;
import com.example.it211ss18b3.repository.*;

import lombok.RequiredArgsConstructor;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;

    public Order createOrder(
            CreateOrderRequest request) {

        String email =
                SecurityContextHolder
                        .getContext()
                        .getAuthentication()
                        .getName();

        User user = userRepository
                .findByEmail(email)
                .orElseThrow();

        Order order = new Order();

        order.setCreatedDate(LocalDateTime.now());
        order.setStatus("PENDING");
        order.setUser(user);

        List<OrderItem> items =
                new ArrayList<>();

        BigDecimal total =
                BigDecimal.ZERO;

        for (OrderItemRequest req :
                request.getItems()) {

            Product product =
                    productRepository
                            .findById(req.getProductId())
                            .orElseThrow();

            OrderItem item =
                    new OrderItem();

            item.setOrder(order);
            item.setProduct(product);
            item.setQuantity(req.getQuantity());
            item.setPriceBuy(product.getPrice());

            total = total.add(
                    product.getPrice().multiply(
                            BigDecimal.valueOf(
                                    req.getQuantity()
                            )
                    )
            );

            items.add(item);
        }

        order.setOrderItems(items);
        order.setTotalMoney(total);

        return orderRepository.save(order);
    }

    public List<Order> myOrders() {

        String email =
                SecurityContextHolder
                        .getContext()
                        .getAuthentication()
                        .getName();

        User user =
                userRepository
                        .findByEmail(email)
                        .orElseThrow();

        return orderRepository.findByUser(user);
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public Order updateStatus(
            Long id,
            String status) {

        Order order =
                orderRepository
                        .findById(id)
                        .orElseThrow();

        order.setStatus(status);

        return orderRepository.save(order);
    }
}