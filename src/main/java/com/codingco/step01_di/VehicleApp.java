package com.codingco.step01_di;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class VehicleApp {
    public static void main(String[] args) {
        try (ClassPathXmlApplicationContext context =
                     new ClassPathXmlApplicationContext("step01-beans.xml")) {
            context.getBean("vehicleService", VehicleService.class).driver();
        }
    }
}
