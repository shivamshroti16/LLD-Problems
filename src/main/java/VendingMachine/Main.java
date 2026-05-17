package VendingMachine;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

//useabstractclass
//singletonandfactory
//
public class Main {
    public static void main(String[] args) {

        Product p1 = new Product("Pepsi",10,"PEP");
        Product p2 = new Product("ThumbsUp", 12, "TUP");
        Product p3 = new Product("CocaCola", 14, "COKE");
        Product p4 = new Product("Fanta",16, "FAN");
        Product p5 = new Product("Limca",18,"LIM");



        Map<Product,Integer> mp = new HashMap<>();
        mp.put(p1,15);
        mp.put(p2,15);
        mp.put(p3,15);
        mp.put(p4,15);
        mp.put(p5,15);

        Inventory inventory = new Inventory(mp);
        VendingMachine vendingMachine = new VendingMachine(inventory);

         vendingMachine.getVendingMachineState().addProduct(vendingMachine,inventory);
         Product selectedProduct = vendingMachine.getVendingMachineState().selectProduct(vendingMachine,"PEP");
         if(selectedProduct != null){
             //useEnumLikeToken
             Coin c1 = new Coin(5,2);
             List<Coin> coinList = new ArrayList<>();
             coinList.add(c1);
             Integer totalChange = vendingMachine.getVendingMachineState().insertCoin(vendingMachine, selectedProduct, coinList);
             if(totalChange==0){
                 vendingMachine.getVendingMachineState().dispenseProduct(vendingMachine,selectedProduct);
             }else if(totalChange>0){
                 vendingMachine.getVendingMachineState().getChange(vendingMachine,totalChange);
             }
             else{
                 System.out.println("Entered Money Is less Add " + totalChange*-1 + " more");
                 vendingMachine.setVendingMachineState(new HasCoinState());
             }

         }else{
             System.out.println("Product is Unavailable");
         }





    }
}
