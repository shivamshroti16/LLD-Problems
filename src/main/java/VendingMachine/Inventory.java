package VendingMachine;

import java.util.Map;

public class Inventory {

    Map<Product,Integer> productCounts;

    public Map<Product, Integer> getProductCounts() {
        return productCounts;
    }

    public void setProductCounts(Map<Product, Integer> productCounts) {
        this.productCounts = productCounts;
    }

    Inventory(Map<Product,Integer> productCounts){
        this.productCounts = productCounts;

    }

}
