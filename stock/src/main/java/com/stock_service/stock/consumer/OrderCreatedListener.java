package com.stock_service.stock.consumer;

import com.stock_service.stock.dto.OrderCreatedEvent;
import com.stock_service.stock.dto.StockFailedEvent;
import com.stock_service.stock.dto.StockReservedEvent;
import com.stock_service.stock.model.Inventory;
import com.stock_service.stock.repo.InventoryRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class OrderCreatedListener {

    private final InventoryRepo inventoryRepo;
    private final KafkaTemplate<String,Object> kafkaTemplate;

    @Value("${kafka.topic.stock-reserved}")
    private String reservedTopic;
    @Value("${kafka.topic.stock-failed}")
    private String failedTopic;

    @KafkaListener(topics = "${kafka.topic.order-created}", groupId = "stock-group")
    public void handle(OrderCreatedEvent event) {
        System.out.println("[STOCK SERVICE] Received event: " + event);

        if (event.getProductCode() == null || event.getQuantity() == 0) {
            System.out.println("[STOCK SERVICE] Invalid event data!");
            return; // skip processing
        }

        Inventory inv = inventoryRepo.findById(event.getProductCode())
                .orElseThrow(() -> new RuntimeException("No inventory found with id " + event.getProductCode()));

        System.out.println("[STOCK SERVICE] Inventory found: " + inv);

        if (inv.getAvailable() >= event.getQuantity()) {
            inv.setAvailable(inv.getAvailable() - event.getQuantity());
            inventoryRepo.save(inv);
            System.out.println("[STOCK SERVICE] Stock reserved, sending event...");

            try {
                kafkaTemplate.send(reservedTopic, event.getOrderId().toString(),
                        new StockReservedEvent(event.getOrderId(), event.getProductCode(), event.getQuantity()));
                System.out.println("[STOCK SERVICE] StockReservedEvent sent successfully");
            } catch (Exception e) {
                System.out.println("[STOCK SERVICE] Kafka send failed!");
                e.printStackTrace();
            }
        } else {
            System.out.println("[STOCK SERVICE] Not enough stock, sending failed event...");
            kafkaTemplate.send(failedTopic, event.getOrderId().toString(),
                    new StockFailedEvent(event.getOrderId(), event.getProductCode(), event.getQuantity()));
        }
    }

}

