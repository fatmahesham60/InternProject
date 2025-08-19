package com.orange.carshow.controllers;

import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import com.orange.carshow.services.CarService;
import com.orange.carshow.services.dto.CarDto;


@RestController
@RequestMapping("/cars")
public class CarController {

    private final CarService carService;

    public CarController(CarService carService) {
        this.carService = carService;
    }


    @GetMapping
    public List<CarDto> getCars() {
        return carService.getCars();
    }


    @GetMapping("/expensiveCar")
    public ResponseEntity<CarDto> getMostExpensiveCar() {
        CarDto CarDto = carService.expensiveCar();
        if (CarDto != null) {
            return ResponseEntity.ok(CarDto);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<CarDto> getCarById(@PathVariable Long id) {
        return carService.getCars().stream()
                .filter(car -> id.equals(car.getModel().getId()))
                .findFirst()
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }



    @PostMapping
    public ResponseEntity<CarDto> addNewCar(@RequestBody CarDto carDto) {
        CarDto addedCar = carService.addCar(carDto);
        if (addedCar != null) {
            return ResponseEntity.ok(addedCar);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<CarDto> deleteCar(@PathVariable Long id) {
        CarDto carToDelete = carService.getCarById(id);
        if (carToDelete != null) {
            carService.deleteCarById(id);
            return ResponseEntity.ok(carToDelete);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/filter")
    public ResponseEntity<List<CarDto>> filterCarsByModel(@RequestParam String modelName) {
        List<CarDto> filteredCars = carService.filterCarsByModel(modelName);
        return ResponseEntity.ok(filteredCars);
    }

}






