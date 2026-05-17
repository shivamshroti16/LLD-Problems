package DecoratorDesignPattern;

public class FarmHouse extends BasePizza{

    BasePizza basePizza;

    FarmHouse(BasePizza basePizza){
        this.basePizza = basePizza;
    }

    @Override
    public int cost() {
        return 50;
    }
}
