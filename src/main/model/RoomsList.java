package model;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import java.util.Random;
import java.util.Map;
import java.util.HashMap;

public class RoomsList {

    public static final List<Room> roomsList = new ArrayList<>();
    public static final List<EnumSet<Room.Opening>> openingsList = new ArrayList<>();
    public List<int[][]> structureList4by4;
    public List<int[][]> structureList4by8;
    public List<int[][]> structureList8by4;
    public List<int[][]> structureList8by8;
    public List<Room> roomsList4by4;
    public List<Room> roomsList4by8;
    public List<Room> roomsList8by4;
    public List<Room> roomsList8by8;
    private Random random;

    public RoomsList() {

        // 0 = empty
        // 1 = wall
        // 2 = spikes
        // 3 = ladder
        // 4 = spikes and ladder
        random = new Random();
        openingsList.add(EnumSet.of(Room.Opening.Up));
        openingsList.add(EnumSet.of(Room.Opening.Up, Room.Opening.Down));
        openingsList.add(EnumSet.of(Room.Opening.Up, Room.Opening.Left));
        openingsList.add(EnumSet.of(Room.Opening.Up, Room.Opening.Right));
        openingsList.add(EnumSet.of(Room.Opening.Up, Room.Opening.Left, Room.Opening.Right));
        openingsList.add(EnumSet.of(Room.Opening.Up, Room.Opening.Left, Room.Opening.Down));
        openingsList.add(EnumSet.of(Room.Opening.Up, Room.Opening.Right, Room.Opening.Down));
        openingsList.add(EnumSet.of(Room.Opening.Up, Room.Opening.Left, Room.Opening.Right, Room.Opening.Down));
        openingsList.add(EnumSet.of(Room.Opening.Down));
        openingsList.add(EnumSet.of(Room.Opening.Left, Room.Opening.Down));
        openingsList.add(EnumSet.of(Room.Opening.Right, Room.Opening.Down));
        openingsList.add(EnumSet.of(Room.Opening.Left, Room.Opening.Right, Room.Opening.Down));
        openingsList.add(EnumSet.of(Room.Opening.Left, Room.Opening.Right));
        openingsList.add(EnumSet.of(Room.Opening.Left));
        openingsList.add(EnumSet.of(Room.Opening.Right));

        for (EnumSet<Room.Opening> opening : openingsList) {

            structureList4by4 = generateStructure(opening, 4, 4).get(0);
            structureList4by8 = generateStructure(opening, 4, 8).get(1);
            structureList8by4 = generateStructure(opening, 8, 4).get(2);
            structureList8by8 = generateStructure(opening, 8, 8).get(3);

            for (int[][] structure : structureList4by4) {
                roomsList4by4.add(new Room(structure, opening));
            }
            for (int[][] structure : structureList4by8) {
                roomsList4by8.add(new Room(structure, opening));
            }
            for (int[][] structure : structureList8by4) {
                roomsList8by4.add(new Room(structure, opening));
            }
            for (int[][] structure : structureList8by8) {
                roomsList8by8.add(new Room(structure, opening));
            }

            roomsList.addAll(roomsList4by4);
            roomsList.addAll(roomsList4by8);
            roomsList.addAll(roomsList8by4);
            roomsList.addAll(roomsList8by8);
        }
    }

    public List<Room> getRoomsList() {
        return roomsList;
    }

    // TODO: Variations
    public Map<String, List<int[][]>> generateStructure(EnumSet<Room.Opening> openings, int rows, int cols) {

        int[][] structureDefault = new int[rows][cols];
        int[][] structureSpikes = new int[rows][cols];

        List<int[][]> structureDefaultList = new ArrayList<>();
        List<int[][]> structureSpikesList = new ArrayList<>();
        List<int[][]> structureLadderList = new ArrayList<>();
        List<int[][]> structureSpikesLadderList = new ArrayList<>();

        structureDefaultList.add(structureDefault);
        structureSpikesList.add(structureSpikes);

        Map<String, List<int[][]>> structuresMap = new HashMap<>();

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (r == 0 || r == rows - 1 || c == 0 || c == cols - 1) {
                    structureDefault[r][c] = 1;
                    structureSpikes[r][c] = 1;
                } else {
                    structureDefault[r][c] = 0;
                    structureSpikes[r][c] = 0;
                }
            }
        }

        if (openings.contains(Room.Opening.Up)) {
            for (int i = 1; i < cols - 1; i++) {
                structureDefault[0][i] = 0;
                structureSpikes[0][i] = 0;
            }
        }
        if (openings.contains(Room.Opening.Down)) {
            for (int i = 1; i < cols - 1; i++) {
                structureDefault[rows - 1][i] = 0;
                structureSpikes[rows - 1][i] = 0;
            }
        }

        if (openings.contains(Room.Opening.Left)) {
            for (int i = 1; i < rows - 1; i++) {
                structureDefault[i][0] = 0;
                structureSpikes[i][0] = 0;
            }
        }
        if (openings.contains(Room.Opening.Right)) {
            for (int i = 1; i < rows - 1; i++) {
                structureDefault[i][cols - 1] = 0;
                structureSpikes[i][cols - 1] = 0;
            }
        }

        // spike variation
        if (!openings.contains(Room.Opening.Down)) {
            for (int i = 1; i < cols - 1; i++) {
                structureSpikes[rows - 1][i] = 2;
            }
        }

        // ladder variations
        if (rows >= 8) {
            for (int c = 1; c < cols - 1; c++) {

                // Ladder w/o Spikes
                for (int ladderHeight = 3; ladderHeight < rows - 1; ladderHeight++) {
                    int[][] ladderCopy = deepCopy(structureDefault);
                    for (int i = 0; i <= ladderHeight; i++) {
                        ladderCopy[i][c] = 3;
                    }
                    structureLadderList.add(ladderCopy);
                }

                for (int ladderHeight = 3; ladderHeight < rows - 1; ladderHeight++) {
                    int[][] spikesLadderCopy = deepCopy(structureSpikes);
                    for (int i = 0; i < ladderHeight; i++) {
                        spikesLadderCopy[i][c] = 3;
                    }
                    structureSpikesLadderList.add(spikesLadderCopy);
                }
            }
        }

        structuresMap.put(rows + "*" + cols + "_default", structureDefaultList);
        structuresMap.put(rows + "*" + cols + "_spikes", structureSpikesList);
        structuresMap.put(rows + "*" + cols + "_ladder", structureLadderList);
        structuresMap.put(rows + "*" + cols + "_spikesLadder", structureSpikesLadderList);

        return structuresMap;
    }

    public Room pickRandomRoom() {
        int r = random.nextInt(4);

        switch (r) {
            case 0:
                return roomsList4by4.get(random.nextInt(roomsList4by4.size()));
            case 1:
                return roomsList4by8.get(random.nextInt(roomsList4by8.size()));
            case 2:
                return roomsList8by4.get(random.nextInt(roomsList8by4.size()));
            case 3:
                return roomsList8by8.get(random.nextInt(roomsList8by8.size()));
            default:
                return null;
        }
    }

    private int[][] deepCopy(int[][] original) {
        int[][] copy = new int[original.length][];
        for (int i = 0; i < original.length; i++) {
            copy[i] = original[i].clone(); // clone each row
        }
        return copy;
    }
}
