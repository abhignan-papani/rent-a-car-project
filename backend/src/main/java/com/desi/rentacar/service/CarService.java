package com.desi.rentacar.service;

import com.desi.rentacar.model.Car;
import com.desi.rentacar.repository.CarRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.persistence.EntityNotFoundException;
import java.util.List;

@Service
public class CarService {
    
    @Autowired
    private CarRepository carRepository;
    
    public List<Car> getAllCars() {
        return carRepository.findAll();
    }
    
    public List<Car> getAvailableCars() {
        return carRepository.findByAvailabilityTrue();
    }
    
    public Car getCarById(Long id) {
        return carRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Car not found with id: " + id));
    }
    
    public Car createCar(Car car) {
        return carRepository.save(car);
    }
    
    public Car updateCar(Long id, Car carDetails) {
        Car car = getCarById(id);
        car.setMake(carDetails.getMake());
        car.setModel(carDetails.getModel());
        car.setYear(carDetails.getYear());
        car.setColor(carDetails.getColor());
        car.setPricePerDay(carDetails.getPricePerDay());
        car.setAvailability(carDetails.getAvailability());
        car.setSeats(carDetails.getSeats());
        car.setTransmission(carDetails.getTransmission());
        car.setFuelType(carDetails.getFuelType());
        
        return carRepository.save(car);
    }
    
    public void deleteCar(Long id) {
        Car car = getCarById(id);
        carRepository.delete(car);
    }
    
    public Car updateCarPrice(Long id, double newPrice) {
        Car car = getCarById(id);
        car.setPricePerDay(java.math.BigDecimal.valueOf(newPrice));
        return carRepository.save(car);
    }
    
    public Car updateCarAvailability(Long id, boolean availability) {
        Car car = getCarById(id);
        car.setAvailability(availability);
        return carRepository.save(car);
    }
}
