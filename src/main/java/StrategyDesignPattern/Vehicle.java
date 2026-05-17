package StrategyDesignPattern;

import StrategyDesignPattern.strategy.DriveClass;

public class Vehicle {
    DriveClass driveClass;

    Vehicle(DriveClass driveClass){
        this.driveClass = driveClass;
    }

    public void drive(){
        driveClass.drive();
    }
}
