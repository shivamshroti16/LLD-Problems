package StrategyDesignPattern;

import StrategyDesignPattern.strategy.OffRoad;

public class OffRoadCar extends Vehicle{

    public OffRoadCar(){
        super(new OffRoad());
    }
}
