package StrategyDesignPattern;

import StrategyDesignPattern.strategy.Passenger;

public class PassengerCar extends Vehicle{

    public PassengerCar(){
        super(new Passenger());
    }
}
