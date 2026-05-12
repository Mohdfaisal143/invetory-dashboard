package com.inventory_dashboard.controller;

import com.inventory_dashboard.dto.MovementSummary;
import com.inventory_dashboard.entity.Movement;
import com.inventory_dashboard.service.MovementService;

import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/movements")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000")
public class MovementController {

    private final MovementService service;

    @GetMapping
    public Page<Movement> getMovements(

            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String movementType,
            @RequestParam(required = false) String from,
            @RequestParam(required = false) String to

    ) {

        return service.getMovements(
                page,
                size,
                movementType,
                from,
                to
        );
    }

    @GetMapping("/export")
    public List<Movement> exportData(

            @RequestParam(required = false) String movementType

    ) {

        return service.exportData(movementType);
    }

    @GetMapping("/summary")
    public List<MovementSummary> getSummary() {

        return service.getSummary();
    }
}