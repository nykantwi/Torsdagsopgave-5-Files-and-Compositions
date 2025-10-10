package Task3;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {
        //Instatiate af 3 ny rooms
        Room room = new Room();
        Room room2 = new Room();
        Room room3 = new Room();

        ArrayList<Room> collection=new ArrayList<>();
        collection.add(room);
        collection.add(room2);
        collection.add(room3);

        //Instantiate af en ny building med de tre room jeg har lavet
        Building buildings = new Building (3,collection);
    }
    public static int countLampsInBuilding(Building building) {
        int totalLamps = 0;
        for (Room room : building.getRooms()) {
            totalLamps += room.getNumberOfLamps();
        }
        return totalLamps;
    }
    public int countWingsInBuilding(Building building) {
        int totalWings = 0;

        return totalWings;
    }

    public int countRoomsInBuilding(Building building) {
        int totalRooms = 0;
        return totalRooms;
    }
    public boolean isNormal(Building building) {

        return building.getNumberOfFloors() <= building.getRooms().size();
    }
}
