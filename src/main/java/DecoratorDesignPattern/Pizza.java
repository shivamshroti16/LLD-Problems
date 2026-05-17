package DecoratorDesignPattern;

public class Pizza {
    public static void main(String args[]){
        BasePizza basePizza = new Margherrita();

       int costOfThePizza = new ExtraCheese(basePizza).cost();

       System.out.println("Cost of the pizza Rs "+costOfThePizza);
    }
}
