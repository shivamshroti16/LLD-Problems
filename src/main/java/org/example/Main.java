package org.example;

import StrategyDesignPattern.SportCar;
import StrategyDesignPattern.Vehicle;

public class Main {
    public static void main(String[] args) {
        Vehicle vehicle = new SportCar();
        vehicle.drive();
    }
}