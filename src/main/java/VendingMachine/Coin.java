package VendingMachine;

public class Coin {

    private Integer value;
    private Integer quantity;

    public Integer getValue() {
        return value;
    }

    public void setValue(Integer value) {
        this.value = value;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }


    public Coin(Integer value, Integer quantity) {
        this.value = value;
        this.quantity = quantity;
    }




}
