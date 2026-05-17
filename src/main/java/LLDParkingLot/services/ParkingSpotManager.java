package LLDParkingLot.services;

import LLDParkingLot.dto.ParkingSpot;
import LLDParkingLot.dto.Vehicle;
import LLDParkingLot.enums.VehicleType;

import java.util.List;

public class ParkingSpotManager {

    List<ParkingSpot> parkingSpots;

    public void addParkingSpot(ParkingSpot parkingSpot){
        parkingSpots.add(parkingSpot);
    }

    public void removeParkingSpot(ParkingSpot parkingSpot){
         parkingSpots.remove(parkingSpot);
    }

    public ParkingSpot findParkingSpot(Vehicle vehicleType){
        for(ParkingSpot parkingSpot : parkingSpots){
            if(parkingSpot.getEmpty() && parkingSpot.getVehcile() == vehicleType){
                return parkingSpot;
            }
        }
        return null;
    }

    public void updateParkingSpot(ParkingSpot parkingSpot){

    }

    public void updateParkingSpotStatus(ParkingSpot parkingSpot){

    }

}
