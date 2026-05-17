package VendingMachine;

import java.util.List;

public class SelectProductState implements VendingMachineState {
    @Override
    public void addProduct(VendingMachine vendingMachine,Inventory inventory) {
        System.out.println("This is a wrong state");
        return;
    }

    @Override
    public Product selectProduct(VendingMachine vendingMachine,String productCode){

        Product selectedProduct = vendingMachine.getInventory().getProductCounts().keySet().stream()
                .filter(product -> product.getProductCode().equals(productCode))
                .findFirst()
                .orElse(null);
        if (selectedProduct != null) {
            Integer count = vendingMachine.getInventory().getProductCounts().get(selectedProduct);
            if(count>0){
                vendingMachine.setVendingMachineState(new HasCoinState());
                return selectedProduct;
            }else{
                return null;
            }
        }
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
        return;
    }
    @Override
    public Integer getChange(VendingMachine vendingMachine,Integer change){
        System.out.println("This is a wrong state");
        return null;
    }
}
