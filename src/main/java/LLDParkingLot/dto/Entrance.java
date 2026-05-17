//package LLDParkingLot.dto;
//
//import LLDParkingLot.services.ParkingSpotManager;
//
//public class Entrance {
//
//    private Integer id;
//    private String name;
//    private Integer number;
//
//    public Entrance(Integer id, String name, Integer number) {
//        this.id = id;
//        this.name = name;
//        this.number = number;
//    }
//
//    public ParkingTicket findParkingSpot(Vehicle vehicle, ParkingSpotManager parkingSpotManager){
//        //find nearest parking spot for the vehicle
//
//       ParkingSpot parkingSpot =  parkingSpotManager.findParkingSpot(vehicle.getVehicleType());
//
//       ParkingTicket parkingTicket = new ParkingTicket(vehicle, System.currentTimeMillis(), parkingSpot);
//        parkingSpot.addVehicle(vehicle);
//        parkingSpotManager.updateParkingSpotStatus(parkingSpot);
//
//        return parkingTicket;
//    }
//}
