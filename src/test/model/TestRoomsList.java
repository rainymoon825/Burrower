package model;

import java.util.List;

// TODO
public class TestRoomsList {
    public static void main(String[] args) {
        RoomsList roomsList = new RoomsList();

        List<Room> allRooms = roomsList.getRoomsList();

        System.out.println("Total rooms generated: " + allRooms.size());
        System.out.println("======================================");

        int count = 1;
        for (Room room : allRooms) {
            System.out.println("Room #" + count++);
            System.out.println("Openings: " + room.getOpening());
            System.out.println("Structure:");
            printMatrix(room.getStructure());
            System.out.println("--------------------------------------");
        }
    }

    private static void printMatrix(int[][] matrix) {
        for (int[] row : matrix) {
            for (int cell : row) {
                System.out.print(cell + " ");
            }
            System.out.println();
        }
    }
}
