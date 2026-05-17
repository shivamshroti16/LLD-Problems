package DecoratorDesignPattern;

public class Mushroom extends Toppings{

    BasePizza basePizza ;

    @Override
    public int cost() {
        return this.basePizza.cost()+100;
    }
}
