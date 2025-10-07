package com.stock_service.stock.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class StockFailedEvent {

    private Long orderId;
    private Integer productCode;
    private int quantity;
}
