public class HotelManagement{


		public static void showMenu() {

    System.out.println("\n===== SMART HOTEL SYSTEM =====");
    System.out.println("1. Show Rooms");
    System.out.println("2. Book Room");
    System.out.println("3. Checkout");
    System.out.println("4. Smart Room Access");
    System.out.println("5. Exit");
    System.out.print("\nEnter Choice : ");

}

public static Room getRoom(int roomNo, Room[] rooms) {

    for (int i = 0; i < rooms.length; i++) {

        if (rooms[i].getRoomNum() == roomNo) {
            return rooms[i];
        }
    }

    return null;
}


public static void showRooms(Room[] rooms) {

    for (int i = 0; i < rooms.length; i++) {
        rooms[i].showRoom();
    }
}

public static void bookRoom(java.util.Scanner sc, Room[] rooms) {

    System.out.println("\n===== CUSTOMER VERIFICATION =====");

    System.out.print("Enter Room Number : ");
    int roomNo = sc.nextInt();
    sc.nextLine();

    System.out.print("Enter Customer Name : ");
    String name = sc.nextLine();

    System.out.print("Enter Phone Number : ");
    String phone = sc.nextLine();

    System.out.print("Enter ID Proof Number : ");
    String id = sc.nextLine().trim().toUpperCase();

	Room selectedRoom = getRoom(roomNo, rooms);

    if (selectedRoom != null) {
        try {
            selectedRoom.bookRoom(name, phone, id);
        }
        catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
	else {
		System.out.println("Invalid Room Number");
}
}


public static void checkOut(java.util.Scanner sc, Room[] rooms) {

    System.out.print("\nEnter Room Number : ");
    int roomNo = sc.nextInt();

	Room selectedRoom = getRoom(roomNo, rooms);

    if (selectedRoom != null) {
        selectedRoom.checkOut();
    }
	else {
		System.out.println("Invalid Room Number");
}
}



public static void smartAccess(java.util.Scanner sc, Room[] rooms) {

    System.out.print("\nEnter Room Number : ");
    int roomNo = sc.nextInt();

    System.out.print("Insert Room Key : ");
    int key = sc.nextInt();

	Room selectedRoom = getRoom(roomNo, rooms);	

    if (selectedRoom != null) {
        selectedRoom.smartAccess(key);
    }
	else {
		System.out.println("Invalid Room Number");
}
}


	public static void main(String[] args){
		java.util.Scanner sc = new java.util.Scanner(System.in);
		int numberOfRooms = 100;
		Room[] rooms = new Room[numberOfRooms];
		for(int i =0;i<rooms.length;i++){
			       int roomNumber = 101 + i;

        if (roomNumber <= 150) {
            rooms[i] = new Room(roomNumber, "AC", 5000);
        }
        else if (roomNumber <= 180) {
            rooms[i] = new Room(roomNumber, "Non-AC", 2500);
        }
        else {
            rooms[i] = new Room(roomNumber, "Suite", 10000);
        }
    
			}
			
		
			int choice;
			
			do {
				showMenu();
              choice = sc.nextInt();
			  switch (choice) {
				case 1:
					showRooms(rooms);
					break;
				case 2:
				
					bookRoom(sc,rooms);			
					break;
				case 3:
					
					checkOut(sc,rooms);
                    break;
				case 4:
					smartAccess(sc,rooms);
                    break;
                case 5:
                    System.out.println("\nThank You For Visiting Our Hotel!");
                    break;
                default:
                    System.out.println("\nInvalid Choice");					
			
			}
		} while (choice !=5);
		
		sc.close();
	}

}