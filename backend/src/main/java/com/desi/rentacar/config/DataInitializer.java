package com.desi.rentacar.config;

import com.desi.rentacar.model.Car;
import com.desi.rentacar.model.ERole;
import com.desi.rentacar.model.Role;
import com.desi.rentacar.model.User;
import com.desi.rentacar.repository.CarRepository;
import com.desi.rentacar.repository.RoleRepository;
import com.desi.rentacar.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private RoleRepository roleRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private CarRepository carRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        // Initialize roles if they don't exist
        initRoles();
        
        // Initialize admin user if it doesn't exist
        initAdminUser();
        
        // Initialize sample cars if none exist
        initSampleCars();
    }
    
    private void initRoles() {
        if (roleRepository.count() == 0) {
            System.out.println("Initializing roles...");
            
            Role userRole = new Role(ERole.ROLE_USER);
            Role adminRole = new Role(ERole.ROLE_ADMIN);
            
            roleRepository.saveAll(Arrays.asList(userRole, adminRole));
            
            System.out.println("Roles initialized successfully!");
        }
    }
    
    private void initAdminUser() {
        if (userRepository.count() == 0) {
            System.out.println("Creating admin user...");
            
            // Create admin user
            User adminUser = new User(
                "Admin User",
                "admin@desi-cars.com",
                passwordEncoder.encode("admin123")
            );
            
            // Assign admin role
            Role adminRole = roleRepository.findByName(ERole.ROLE_ADMIN)
                    .orElseThrow(() -> new RuntimeException("Error: Admin Role not found."));
            
            Set<Role> roles = new HashSet<>();
            roles.add(adminRole);
            adminUser.setRoles(roles);
            
            userRepository.save(adminUser);
            
            // Create regular user
            User regularUser = new User(
                "Regular User",
                "user@desi-cars.com",
                passwordEncoder.encode("user123")
            );
            
            // Assign user role
            Role userRole = roleRepository.findByName(ERole.ROLE_USER)
                    .orElseThrow(() -> new RuntimeException("Error: User Role not found."));
            
            roles = new HashSet<>();
            roles.add(userRole);
            regularUser.setRoles(roles);
            
            userRepository.save(regularUser);
            
            System.out.println("Users created successfully!");
        }
    }
    
    private void initSampleCars() {
        if (carRepository.count() == 0) {
            System.out.println("Creating sample cars...");
            
            Car car1 = new Car();
            car1.setMake("Toyota");
            car1.setModel("Camry");
            car1.setYear(2022);
            car1.setColor("Silver");
            car1.setPricePerDay(new BigDecimal("50.00"));
            car1.setAvailability(true);
            car1.setSeats(5);
            car1.setTransmission("Automatic");
            car1.setFuelType("Gasoline");
            
            Car car2 = new Car();
            car2.setMake("Honda");
            car2.setModel("Accord");
            car2.setYear(2021);
            car2.setColor("Black");
            car2.setPricePerDay(new BigDecimal("55.00"));
            car2.setAvailability(true);
            car2.setSeats(5);
            car2.setTransmission("Automatic");
            car2.setFuelType("Gasoline");
            
            Car car3 = new Car();
            car3.setMake("Ford");
            car3.setModel("Mustang");
            car3.setYear(2023);
            car3.setColor("Red");
            car3.setPricePerDay(new BigDecimal("75.00"));
            car3.setAvailability(true);
            car3.setSeats(4);
            car3.setTransmission("Manual");
            car3.setFuelType("Gasoline");
            
            Car car4 = new Car();
            car4.setMake("Chevrolet");
            car4.setModel("Camaro");
            car4.setYear(2022);
            car4.setColor("Yellow");
            car4.setPricePerDay(new BigDecimal("80.00"));
            car4.setAvailability(true);
            car4.setSeats(4);
            car4.setTransmission("Manual");
            car4.setFuelType("Gasoline");
            
            Car car5 = new Car();
            car5.setMake("BMW");
            car5.setModel("3 Series");
            car5.setYear(2023);
            car5.setColor("Blue");
            car5.setPricePerDay(new BigDecimal("90.00"));
            car5.setAvailability(true);
            car5.setSeats(5);
            car5.setTransmission("Automatic");
            car5.setFuelType("Gasoline");
            
            carRepository.saveAll(Arrays.asList(car1, car2, car3, car4, car5));
            
            System.out.println("Sample cars created successfully!");
        }
    }
}
