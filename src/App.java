import java.util.ArrayList;

public class App {
    public static void main(String[] args) {
        System.out.println("Informacni system hotelu\n");

        Hotel hotel = new Hotel(10);

        Room room1 = new Room(101, 1, 800.0, false);
        Room room2 = new Room(102, 2, 1200.0, false);
        Room room3 = new Room(103, 2, 1500.0, true);
        Room room4 = new Room(201, 3, 2000.0, false);
        Room room5 = new Room(202, 4, 2500.0, false);
        Room room6 = new Room(203, 2, 1300.0, false);
        Room room7 = new Room(301, 1, 900.0, true);

        System.out.println("Pridavani pokoju do hotelu");
        hotel.addRoom(room1);
        hotel.addRoom(room2);
        hotel.addRoom(room3);
        hotel.addRoom(room4);
        hotel.addRoom(room5);
        hotel.addRoom(room6);
        hotel.addRoom(room7);

        System.out.println("\nNastaveni pokoje jako obsazeny ");
        hotel.setRoomToOccupied(101);
        hotel.setRoomToOccupied(102);
        hotel.setRoomToOccupied(103);


        System.out.println("\n-Pocet obsazenych pokoju ");
        System.out.println("Pocet obsazenych pokoju: " + hotel.getOccupiedRoomsCount());

        System.out.println("\nVolne pokoje");
        ArrayList<Room> freeRooms = hotel.getFreeRooms();
        System.out.println("Pocet volnych pokoju: " + freeRooms.size());
        for (Room room : freeRooms) {
            System.out.println(room);
        }

        System.out.println("\nPokoje levnejsi nez 1600 Kc ");
        Room[] cheapRooms = hotel.getRoomsUnderPrice(1600.0);
        System.out.println("Pocet pokoju: " + cheapRooms.length);
        for (Room room : cheapRooms) {
            System.out.println(room);
        }

        System.out.println("\nVolne pokoje se 2 luzky");
        Room[] twinRooms = hotel.getUnoccupiedRoomsWithBeds(2);
        System.out.println("Pocet pokoju: " + twinRooms.length);
        for (Room room : twinRooms) {
            System.out.println(room);
        }

        System.out.println("\nTest kapacity hotelu");
        for (int i = 8; i <= 11; i++) {
            hotel.addRoom(new Room(i, 1, 1000.0, false));
        }
    }
}
