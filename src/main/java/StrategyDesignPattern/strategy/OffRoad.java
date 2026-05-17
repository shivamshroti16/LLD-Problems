package StrategyDesignPattern.strategy;

public class OffRoad implements DriveClass{

    @Override
    public void drive() {
        System.out.println("OffRoad Driving Class");
    }
}
