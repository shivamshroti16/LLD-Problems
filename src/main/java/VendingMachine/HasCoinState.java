package VendingMachine;

import java.util.List;

public class HasCoinState implements VendingMachineState{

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
        int totalMoney = coin.stream()
                .mapToInt(c -> c.getQuantity() * c.getValue())
                .sum();
        if(totalMoney==0){
            vendingMachine.setVendingMachineState(new DispenseState());
        }
        vendingMachine.setVendingMachineState(new GetChangeState());
        return totalMoney-selectedProduct.getPrice();

    }

    @Override
    public void dispenseProduct(VendingMachine vendingMachine,Product finalProduct){
        System.out.println("This is a wrong state");
    }
    @Override
    public Integer getChange(VendingMachine vendingMachine,Integer change){
        System.out.println("This is a wrong state");
        return null;
    }
}
