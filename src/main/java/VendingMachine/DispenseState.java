package VendingMachine;

import java.util.List;

public class DispenseState implements VendingMachineState{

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
        System.out.println("Please Collect Your Item");
        Product selectedProduct = vendingMachine.getInventory().getProductCounts().keySet().stream()
                .filter(product -> product.getProductCode().equals(finalProduct.getProductCode()))
                .findFirst()
                .orElse(null);
        if (selectedProduct != null) {
            Integer count = vendingMachine.getInventory().getProductCounts().get(selectedProduct)-1;
            vendingMachine.getInventory().getProductCounts().put(selectedProduct,count);
        }
        vendingMachine.setVendingMachineState(new IdleState());
        return;

    }
    @Override
    public Integer getChange(VendingMachine vendingMachine,Integer change){
        System.out.println("This is a wrong state");
        return null;
    }
}
