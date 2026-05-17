package VendingMachine;

public class Product {

    private String name;
    private Integer price;
    private String productCode;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getPrice() {
        return price;
    }

    public void setPrice(Integer price) {
        this.price = price;
    }

    public String getProductCode() {
        return productCode;
    }

    public void setProductCode(String productCode) {
        this.productCode = productCode;
    }

    Product(String name,Integer price,String productCode){
        this.name = name;
        this.price = price;
        this.productCode = productCode;
    }
}
