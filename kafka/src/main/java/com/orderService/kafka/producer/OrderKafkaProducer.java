package com.orderService.kafka.producer;

import com.orderService.kafka.dto.OrderCreatedEvent;
import com.orderService.kafka.dto.StockFailedEvent;
import com.orderService.kafka.dto.StockReservedEvent;
import com.orderService.kafka.repo.OrderRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrderKafkaProducer {

    private final KafkaTemplate<String,Object> kafkaTemplate;
    private final OrderRepo orderRepo;

    @Value("${kafka.topic.order-created}")
    private  String topic;

    public void publishOrderCreated(OrderCreatedEvent event){
        System.out.println("Sending kafka payload message to stock ..............");
        kafkaTemplate.send(topic,event);
    }

    @KafkaListener(topics = "${kafka.topic.stock-reserved}", groupId = "order-group")
    public void handleStockReserved(StockReservedEvent event) {
        try {
            orderRepo.findById(event.getOrderId()).ifPresent(order -> {
                order.setStatus("CONFIRMED");
                orderRepo.save(order);
                System.out.println("Order " + event.getOrderId() + " confirmed!");
            });
        } catch (Exception e) {
            System.out.println("updation failed ........................................................");
            e.printStackTrace();
        }

    }


}
