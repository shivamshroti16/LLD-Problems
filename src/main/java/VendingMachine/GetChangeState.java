package VendingMachine;

import java.util.List;

public class GetChangeState implements VendingMachineState{

    @Override
    public void addProduct(VendingMachine vendingMachine,Inventory inventory) {
        System.out.println("This is a wrong state");
    }

    @Override
    public Product selectProduct(VendingMachine vendingMachine,String productCode){
        System.out.println("This is a wrong state");
        return null;
    }

    @Override
    public Integer insertCoin(VendingMachine vendingMachine, Product selectedProduct,List<Coin> coin){
        System.out.println("This is a wrong state");
        return null;
    }

    @Override
    public void dispenseProduct(VendingMachine vendingMachine,Product finalProduct){
        System.out.println("This is a wrong state");
    }
    @Override
    public Integer getChange(VendingMachine vendingMachine,Integer change){
        System.out.println("Please Collect Your Change");
        vendingMachine.setVendingMachineState(new DispenseState());
        return change;
    }
}
