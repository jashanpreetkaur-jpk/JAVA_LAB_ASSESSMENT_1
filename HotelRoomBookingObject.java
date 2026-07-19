package DAY_12;

class HotelRoom {

    int roomNo;
    String roomType;
    double rent;

    HotelRoom() {
        roomNo = 0;
        roomType = "Not Booked";
        rent = 0;
    }

    HotelRoom(int no, String type, double r) {
        roomNo = no;
        roomType = type;
        rent = r;
    }

    void display() {
        System.out.println("Room Number : " + roomNo);
        System.out.println("Room Type   : " + roomType);
        System.out.println("Room Rent   : ₹" + rent);
    }
}

public class HotelRoomBookingObject {

    public static void main(String[] args) {

        HotelRoom room1 = new HotelRoom();

        HotelRoom room2 = new HotelRoom(201, "Deluxe", 3500);

        System.out.println("===== ROOM 1 =====");
        room1.display();

        System.out.println("\n===== ROOM 2 =====");
        room2.display();
    }
}