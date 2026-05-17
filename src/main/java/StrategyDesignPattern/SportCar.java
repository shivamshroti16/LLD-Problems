package StrategyDesignPattern;

import StrategyDesignPattern.strategy.Sport;

public class SportCar extends Vehicle{

    //this is a constructor injection
    public SportCar(){
        super(new Sport());
    };
}
