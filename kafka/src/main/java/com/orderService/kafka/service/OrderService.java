package com.orderService.kafka.service;

import com.orderService.kafka.dto.OrderCreatedEvent;
import com.orderService.kafka.model.Order;
import com.orderService.kafka.producer.OrderKafkaProducer;
import com.orderService.kafka.repo.OrderRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OrderService {

    public final OrderRepo orderRepo;
    private final OrderKafkaProducer producer;

    public void createOrder(Order order){

        Order updatedOrder = orderRepo.save(order);

        producer.publishOrderCreated(new OrderCreatedEvent(updatedOrder.getId(), updatedOrder.getProductCode(),updatedOrder.getQuantity()));


    }
}
