package com.codingco.step01_di;

/** Loosely coupled: knows only the Vehicle interface. */
public class VehicleService {
    private Vehicle vehicle;

    public void setVehicle(Vehicle vehicle) {   // setter injection
        this.vehicle = vehicle;
    }

    public void driver() {
        System.out.println(vehicle.drive());
    }
}
