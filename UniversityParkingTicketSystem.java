package DAY_14;

class ParkingTicket {

    private String vehicleNumber;
    private String vehicleType;
    private double parkingFee;

    public void setTicket(String vehicleNumber, String vehicleType, double parkingFee) {
        this.vehicleNumber = vehicleNumber;
        this.vehicleType = vehicleType;
        this.parkingFee = parkingFee;
    }

    public void displayTicket() {

        System.out.println("===== PARKING TICKET =====");
        System.out.println("Vehicle Number : " + vehicleNumber);
        System.out.println("Vehicle Type   : " + vehicleType);
        System.out.println("Parking Fee    : ₹" + parkingFee);
    }
}

public class UniversityParkingTicketSystem {

    public static void main(String[] args) {

        ParkingTicket ticket = new ParkingTicket();

        ticket.setTicket("PB65AB1234", "Car", 100);

        ticket.displayTicket();
    }
}