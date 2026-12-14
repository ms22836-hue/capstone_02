package com.example.demo;

import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.annotation.Transactional;

@Configuration
public class DataInitializer {

    @Bean
    @Transactional
    public ApplicationRunner seedTestData(Repository userRepository, ViolationRepository violationRepository) {
        return args -> {
            // 이미 데이터가 있으면 재실행 시 중복 삽입하지 않음
            if (userRepository.count() > 0) {
                return;
            }

            User manager = new User();
            manager.setUsername("owner5825");
            manager.setRole("Manager");
            manager.setFirstName("David");
            manager.setLastName("Kim");
            manager.setPassword("0000");
            manager.setPhoneNum(12345678);
            manager.setAddress("123 st");
            manager.setStatus("Active");
            User savedManager = userRepository.save(manager);

            User employee1 = new User();
            employee1.setUsername("test1");
            employee1.setRole("Employee");
            employee1.setFirstName("David");
            employee1.setLastName("Beckham");
            employee1.setPassword("1111");
            employee1.setPhoneNum(1033334444);
            employee1.setAddress("456 st");
            employee1.setStatus("Active");
            userRepository.save(employee1);

            User employee2 = new User();
            employee2.setUsername("test2");
            employee2.setRole("Employee");
            employee2.setFirstName("Lionel");
            employee2.setLastName("Messi");
            employee2.setPassword("2222");
            employee2.setPhoneNum(1044433333);
            employee2.setAddress("789 st");
            employee2.setStatus("Active");
            userRepository.save(employee2);


        };
    }
}

