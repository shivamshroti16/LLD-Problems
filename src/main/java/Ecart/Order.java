package Ecart;

import java.util.function.Predicate;

public class Order {

    public static void main(String args[]){
        System.out.println("checking and understanding things");

        Predicate<Integer> p = (Integer i) -> i%2 == 0;

        System.out.println(p.test(10));

    }

}
