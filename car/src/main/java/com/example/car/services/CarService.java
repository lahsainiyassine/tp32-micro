package com.example.car.services;

import com.example.car.entities.Car;
import com.example.car.models.CarResponse;
import com.example.car.models.Client;
import com.example.car.repositories.CarRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CarService {
    private final CarRepository carRepository;
    private final RestTemplate restTemplate;
    private static final String URL = "http://localhost:8888/SERVICE-CLIENT";

    public List<CarResponse> findAll() {
        List<Car> cars = carRepository.findAll();
        Client[] clients = new Client[0];
        try {
            ResponseEntity<Client[]> response = restTemplate.getForEntity(URL + "/api/client", Client[].class);
            if (response.getBody() != null) {
                clients = response.getBody();
            }
        } catch (Exception ignored) {
        }
        List<Client> clientList = Arrays.asList(clients);
        return cars.stream().map(car -> mapToCarResponse(car, clientList)).toList();
    }

    public CarResponse findById(Long id) throws Exception {
        Car car = carRepository.findById(id).orElseThrow(() -> new Exception("Invalid Car ID"));
        Client client = null;
        try {
            client = restTemplate.getForObject(URL + "/api/client/" + car.getClient_id(), Client.class);
        } catch (Exception ignored) {
        }
        return CarResponse.builder()
                .id(car.getId())
                .brand(car.getBrand())
                .model(car.getModel())
                .matricule(car.getMatricule())
                .client(client)
                .build();
    }

    private CarResponse mapToCarResponse(Car car, List<Client> clients) {
        Client foundClient = clients.stream()
                .filter(c -> c.getId() != null && c.getId().equals(car.getClient_id()))
                .findFirst()
                .orElse(null);
        return CarResponse.builder()
                .id(car.getId())
                .brand(car.getBrand())
                .model(car.getModel())
                .matricule(car.getMatricule())
                .client(foundClient)
                .build();
    }
}
