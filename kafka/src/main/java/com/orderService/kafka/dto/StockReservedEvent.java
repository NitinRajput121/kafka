package com.orderService.kafka.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class StockReservedEvent {

    private Long orderId;
    private Integer productCode;
    private Integer quantity;

}
