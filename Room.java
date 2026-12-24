public class Room {
    private int roomNum;
    private String roomType;
    private int roomPrice;
    private boolean occupied = false;
    private Customer customer;

    public Room(int roomNum, String roomType, int roomPrice) {
        this.roomNum = roomNum;
        this.roomType = roomType;
        this.roomPrice = roomPrice;
    }

    public void showRoom() {
        System.out.println("\nRoom Number : " + roomNum);
        System.out.println("Room Type   : " + roomType);
        System.out.println("Room Price  : ₹" + roomPrice);
        System.out.println("Status      : " + (occupied ? "Occupied" : "Available"));
    }

    public void bookRoom(String name, String phone, String id) {
        if (!occupied) {
            customer = new Customer(name, phone, id);
            occupied = true;
            System.out.println("\nID Verification Successful");
            System.out.println("Room Booked Successfully!");
            System.out.println("Welcome " + customer.getName());
        } else {
            System.out.println("\nRoom Already Occupied");
        }
    }

    public void checkOut() {
        if (occupied) {
            System.out.println("\nCustomer Checked Out Successfully");
            occupied = false;
            customer = null;
        } else {
            System.out.println("\nRoom Already Empty");
        }
    }

    public void smartAccess(int key) {
        if (occupied && key == roomNum) {
            System.out.println("\nCorrect Key");
            System.out.println("Lights ON");
            System.out.println("AC Started");
            System.out.println("Welcome To Your Room");
        } else {
            System.out.println("\nWrong Key");
            System.out.println("Access Denied");
        }
    }

    public int getRoomNum() {
        return roomNum;
    }

    public String getRoomType() {
        return roomType;
    }

    public int getRoomPrice() {
        return roomPrice;
    }

    public boolean isOccupied() {
        return occupied;
    }

    public Customer getCustomer() {
        return customer;
    }
}
