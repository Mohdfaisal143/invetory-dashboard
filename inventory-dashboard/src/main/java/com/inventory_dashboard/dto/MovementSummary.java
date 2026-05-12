package com.inventory_dashboard.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class MovementSummary {

    private String movementType;

    private Integer totalQuantity;
}