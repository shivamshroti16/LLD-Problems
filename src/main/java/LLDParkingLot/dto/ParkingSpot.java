package LLDParkingLot.dto;

import LLDParkingLot.enums.VehicleType;


public class ParkingSpot {

    private Integer id;
    private Boolean isEmpty ;
    private Vehicle vehcile;
    private Integer price;

    public ParkingSpot(Integer id, Boolean isEmpty, Vehicle vehcile, Integer price) {
        this.id = id;
        this.isEmpty = isEmpty;
        this.vehcile = vehcile;
        this.price = price;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Boolean getEmpty() {
        return isEmpty;
    }

    public void setEmpty(Boolean empty) {
        isEmpty = empty;
    }

    public Vehicle getVehcile() {
        return vehcile;
    }

    public void setVehcile(Vehicle vehcile) {
        this.vehcile = vehcile;
    }

    public Integer getPrice() {
        return price;
    }

    public void setPrice(Integer price) {
        this.price = price;
    }


    private void addVehicle(Vehicle vehicle){
        if(this.isEmpty){
            this.isEmpty = false;
        }
    }


    private void removeVehicle(Vehicle vehicle){
        if(!this.isEmpty){
            this.isEmpty = true;
        }
    }





}
