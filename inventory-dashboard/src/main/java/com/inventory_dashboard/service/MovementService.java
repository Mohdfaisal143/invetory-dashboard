package com.inventory_dashboard.service;

import com.inventory_dashboard.dto.MovementSummary;
import com.inventory_dashboard.entity.Movement;
import com.inventory_dashboard.repository.MovementRepository;
import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MovementService {

    private final MovementRepository repository;

    public Page<Movement> getMovements(

            int page,
            int size,
            String movementType,
            String from,
            String to

    ) {

        Pageable pageable = PageRequest.of(page, size);

        List<Movement> all = repository.findAll();

        List<Movement> filtered = all.stream()

                .filter(m ->
                        movementType == null ||
                                movementType.isEmpty() ||
                                m.getMovementType().equalsIgnoreCase(movementType)
                )

                .filter(m -> {

                    if (from == null || from.isEmpty()) {
                        return true;
                    }

                    return m.getTimestamp()
                            .substring(0, 10)
                            .compareTo(from) >= 0;
                })

                .filter(m -> {

                    if (to == null || to.isEmpty()) {
                        return true;
                    }

                    return m.getTimestamp()
                            .substring(0, 10)
                            .compareTo(to) <= 0;
                })

                .collect(Collectors.toList());

        int start = (int) pageable.getOffset();

        int end = Math.min(start + pageable.getPageSize(), filtered.size());

        List<Movement> output = filtered.subList(start, end);

        return new PageImpl<>(output, pageable, filtered.size());
    }

    public List<Movement> exportData(String movementType) {

        if (movementType == null || movementType.isEmpty()) {

            return repository.findAll();
        }

        return repository.findAll()
                .stream()
                .filter(m -> m.getMovementType().equalsIgnoreCase(movementType))
                .collect(Collectors.toList());
    }

    public List<MovementSummary> getSummary() {

        List<Movement> all = repository.findAll();

        int inQty = all.stream()
                .filter(m -> m.getMovementType().equals("IN"))
                .mapToInt(Movement::getQuantity)
                .sum();

        int outQty = all.stream()
                .filter(m -> m.getMovementType().equals("OUT"))
                .mapToInt(Movement::getQuantity)
                .sum();

        return List.of(
                new MovementSummary("IN", inQty),
                new MovementSummary("OUT", outQty)
        );
    }
}