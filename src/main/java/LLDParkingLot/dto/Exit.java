package LLDParkingLot.dto;

public class Exit {
    private Integer id;
    private String name;
    private Integer number;

    public Exit(Integer id, String name, Integer number) {
        this.id = id;
        this.name = name;
        this.number = number;
    }

    public void calculatePrice(ParkingTicket parkingTicket){
        //calculate price
    }

    public void updateParkingSpotStatus(ParkingSpot parkingSpot){
        //update parking spot status
    }

    public void payment(ParkingTicket parkingTicket){
        //payment
    }
}
