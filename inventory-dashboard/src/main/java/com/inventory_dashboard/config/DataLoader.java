package com.inventory_dashboard.config;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.inventory_dashboard.entity.Movement;
import com.inventory_dashboard.repository.MovementRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import java.io.InputStream;
import java.util.List;

@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {

    private final MovementRepository repository;

    @Override
    public void run(String... args) throws Exception {

        ObjectMapper mapper = new ObjectMapper();

        InputStream inputStream =
                new ClassPathResource(
                        "mock_movements.json"
                ).getInputStream();

        List<Movement> movements =
                mapper.readValue(
                        inputStream,
                        new TypeReference<List<Movement>>() {}
                );

        repository.saveAll(movements);

        System.out.println("Data Loaded Successfully");
    }
}