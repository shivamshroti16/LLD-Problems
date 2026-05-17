//package LLDParkingLot;
//
//import LLDParkingLot.dto.Entrance;
//import LLDParkingLot.dto.Exit;
//import LLDParkingLot.dto.ParkingSpot;
//import LLDParkingLot.dto.Vehicle;
//import LLDParkingLot.enums.VehicleType;
//import LLDParkingLot.services.ParkingSpotManager;
//
//public class Main {
//
//    public static void main(String args[]){
//
//        Vehicle bike = new Vehicle("123", VehicleType.TWOWHEELER);
//        Vehicle car = new Vehicle("456", VehicleType.FOURWHEELER);
//
//        ParkingSpot parkingSpot = new ParkingSpot(1, true, VehicleType.TWOWHEELER, 10);
//        ParkingSpot parkingSpot1 = new ParkingSpot(2, true, VehicleType.FOURWHEELER, 20);
//        ParkingSpot parkingSpot2 = new ParkingSpot(3, true, VehicleType.FOURWHEELER, 20);
//        ParkingSpot parkingSpot3 = new ParkingSpot(4, true, VehicleType.TWOWHEELER, 10);
//        ParkingSpot parkingSpot4 = new ParkingSpot(5, true, VehicleType.TWOWHEELER, 10);
//
//        ParkingSpotManager parkingSpotManager = new ParkingSpotManager();
//        parkingSpotManager.addParkingSpot(parkingSpot);
//        parkingSpotManager.addParkingSpot(parkingSpot1);
//        parkingSpotManager.addParkingSpot(parkingSpot2);
//        parkingSpotManager.addParkingSpot(parkingSpot3);
//        parkingSpotManager.addParkingSpot(parkingSpot4);
//
//        Entrance entrance = new Entrance(1, "Main Entrance", 1);
//        Exit exit = new Exit(1, "Main Exit", 1);
//
//        entrance.findParkingSpot(bike);
//        entrance.findParkingSpot(car);
//
//        exit.calculatePrice(null);
//        exit.payment(null);
//    }
//}
