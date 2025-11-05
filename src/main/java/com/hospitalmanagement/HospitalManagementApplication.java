package com.hospitalmanagement;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = {
        "com.hospitalmanagement.config",
        "com.hospitalmanagement.controller",
        "com.hospitalmanagement.service",
        "com.hospitalmanagement.repository",
        "com.hospitalmanagement.util"
})
public class HospitalManagementApplication {

    public static void main(String[] args) {
        SpringApplication.run(HospitalManagementApplication.class, args);
    }
}
