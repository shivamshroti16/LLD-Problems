package StrategyDesignPattern.strategy;

public class Sport implements DriveClass{

    @Override
    public void drive() {
        System.out.println("Sport Driving Class");
    }
}
