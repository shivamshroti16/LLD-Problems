package StrategyDesignPattern;

public class Strategy {

    //Helps to define multiple algorithm for the task and we can select any algorithm depending on the situation
    public static void main(String args[]){
        Vehicle vehicle = new SportCar();
        vehicle.drive();
    }
}
