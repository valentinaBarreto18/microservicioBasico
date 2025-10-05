package com.example.orderservice.service;

import com.example.orderservice.dto.OrderWithUserDTO;
import com.example.orderservice.dto.UserDTO;
import com.example.orderservice.model.Order;
import com.example.orderservice.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final WebClient.Builder webClientBuilder;

    @Value("${user-service.url}")
    private String userServiceUrl;

    public Flux<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public Mono<OrderWithUserDTO> getOrderWithUser(Long orderId) {
        return orderRepository.findById(orderId)
                .flatMap(order -> {
                    WebClient webClient = webClientBuilder.baseUrl(userServiceUrl).build();

                    return webClient.get()
                            .uri("/api/users/" + order.getUserId())
                            .retrieve()
                            .bodyToMono(UserDTO.class)
                            .map(user -> new OrderWithUserDTO(order, user));
                });
    }

    public Mono<Order> createOrder(Order order) {
        order.setCreatedAt(LocalDateTime.now());
        return orderRepository.save(order);
    }

    public Flux<Order> getOrdersByUserId(Long userId) {
        return orderRepository.findByUserId(userId);
    }
}