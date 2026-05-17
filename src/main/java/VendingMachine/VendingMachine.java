package VendingMachine;

public class VendingMachine {

    private Inventory inventory;

    public VendingMachineState getVendingMachineState() {
        return vendingMachineState;
    }

    private VendingMachineState vendingMachineState;


    public Inventory getInventory() {
        return inventory;
    }

    public void setInventory(Inventory inventory) {
        this.inventory = inventory;
    }


    public VendingMachine(Inventory inventory) {
        this.vendingMachineState = new IdleState();
        this.inventory = inventory;
    }

    public void setVendingMachineState(VendingMachineState vendingMachineState) {
        this.vendingMachineState = vendingMachineState;
    }


}
