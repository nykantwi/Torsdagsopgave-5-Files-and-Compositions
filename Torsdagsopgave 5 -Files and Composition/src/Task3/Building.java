package Task3;

import java.util.ArrayList;

    public class Building {
    private ArrayList<Room> rooms= new ArrayList<>();
    private int numberOfFloors;

    public Building(int numberOfFloors, ArrayList<Room> rooms) {
        this.numberOfFloors = numberOfFloors;
        this.rooms = rooms;
    }

    public int getNumberOfFloors() {
        return numberOfFloors;
    }

    private void setNumberOfFloors(int numberOfFloors) {
        this.numberOfFloors = numberOfFloors;
    }

    public ArrayList<Room> getRooms() {
        return rooms;
    }

    private void setRooms(ArrayList<Room> rooms) {
        this.rooms = rooms;
    }
}
