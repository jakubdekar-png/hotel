import java.util.ArrayList;

public class Hotel {
    private Room[] rooms;

    public Hotel(int capacity) {
        this.rooms = new Room[capacity];
    }

    public void addRoom(Room room) {
        for (int i = 0; i < rooms.length; i++) {
            if (rooms[i] == null) {
                rooms[i] = room;
                System.out.println("Pokoj c. " + room.getNumber() + " byl uspesne pridan do hotelu.");
                return;
            }
        }
        System.out.println("Nelze pridat pokoj - hotel je plne obsazen (kapacita: " + rooms.length + ")");
    }

    public void setRoomToOccupied(int number) {
        for (int i = 0; i < rooms.length; i++) {
            if (rooms[i] != null && rooms[i].getNumber() == number) {
                if (rooms[i].isOccupied()) {
                    System.out.println("Pokoj c. " + number + " je jiz obsazen.");
                } else {
                    rooms[i].setOccupied(true);
                    System.out.println("Pokoj c. " + number + " byl nastaven jako obsazeny.");
                }
                return;
            }
        }
        System.out.println("Pokoj c. " + number + " nebyl v hotelu nalezen.");
    }

    public int getOccupiedRoomsCount() {
        int count = 0;
        for (int i = 0; i < rooms.length; i++) {
            if (rooms[i] != null && rooms[i].isOccupied()) {
                count++;
            }
        }
        return count;
    }

    public ArrayList<Room> getFreeRooms() {
        ArrayList<Room> freeRooms = new ArrayList<>();
        for (int i = 0; i < rooms.length; i++) {
            if (rooms[i] != null && !rooms[i].isOccupied()) {
                freeRooms.add(rooms[i]);
            }
        }
        return freeRooms;
    }

    public Room[] getRoomsUnderPrice(double price) {
        ArrayList<Room> roomsList = new ArrayList<>();
        for (int i = 0; i < rooms.length; i++) {
            if (rooms[i] != null && rooms[i].getPricePerNight() < price) {
                roomsList.add(rooms[i]);
            }
        }
        return roomsList.toArray(new Room[0]);
    }

    public Room[] getUnoccupiedRoomsWithBeds(int beds) {
        ArrayList<Room> roomsList = new ArrayList<>();
        for (int i = 0; i < rooms.length; i++) {
            if (rooms[i] != null && !rooms[i].isOccupied() && rooms[i].getBeds() == beds) {
                roomsList.add(rooms[i]);
            }
        }
        return roomsList.toArray(new Room[0]);
    }
}
