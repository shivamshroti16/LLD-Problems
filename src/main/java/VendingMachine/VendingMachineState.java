package VendingMachine;

import java.util.List;

public interface VendingMachineState {

    void addProduct(VendingMachine vendingMachine,Inventory inventory);
    Product selectProduct(VendingMachine vendingMachine,String productCode);
    Integer insertCoin(VendingMachine vendingMachine, Product selectedProduct,List<Coin> coin);
    void dispenseProduct(VendingMachine vendingMachine,Product finalProduct);
    Integer getChange(VendingMachine vendingMachine,Integer change);
}
