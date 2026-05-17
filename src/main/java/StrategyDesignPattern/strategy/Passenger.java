package StrategyDesignPattern.strategy;

public class Passenger implements  DriveClass{

    @Override
    public void drive() {
        System.out.println("Passenger Driving Class");
    }
}
