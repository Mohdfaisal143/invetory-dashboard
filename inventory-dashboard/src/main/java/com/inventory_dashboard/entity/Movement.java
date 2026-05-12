package com.inventory_dashboard.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;



@Entity
@Data
public class Movement {

    @Id
    private String id;

    private String timestamp;

    private String sku;

    private String movementType;

    private Integer quantity;
}