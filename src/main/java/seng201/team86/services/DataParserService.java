package seng201.team86.services;

import javafx.scene.layout.AnchorPane;
import seng201.team86.Enums.Material;
import seng201.team86.RaceSimulation.*;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 *
 */
public class DataParserService {

    private static final String LEADERBOARD_DELIMITER = ","; // ripoff csv

    /**
     * Reads all lines of a file on the classpath relative to /gameData.
     * @param resourcePath e.g. "/gameData/Roads/jpR1DR.txt"
     */
    public static List<String> loadLinesFromFile(String resourcePath) {
        try (InputStream in = DataParserService.class.getResourceAsStream(resourcePath)) {
            if (in == null) {
                throw new IOException("Resource not found: " + resourcePath);
            }
            try (BufferedReader reader = new BufferedReader(new InputStreamReader(in))) {
                return reader.lines().collect(Collectors.toList());
            }
        } catch (IOException e) {
            System.err.println("Failed to load resource: " + resourcePath);
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    /**
     * Load a road for a route (for a map) from a .txt file of Vector2 coordinates and materials.
     * @param routeName The name of the route
     * @param plane The JavaFX pane to attach elements to
     * @return A Road object constructed from data file
     */
    public static Road loadRoad(String routeName, AnchorPane plane) {
        String resPath = "/gameData/Roads/" + routeName + ".txt";
        List<String> rawLines = loadLinesFromFile(resPath);
        ArrayList<String> fileLines = new ArrayList<>(rawLines);

        ArrayList<Vector2> nodes = new ArrayList<>();
        ArrayList<Material> materials = new ArrayList<>();
        double roadRadius = 120d;

        for (String line : fileLines) {
            String[] parts = line.split("\\s+");
            double x = Double.parseDouble(parts[0]);
            double y = Double.parseDouble(parts[1]);
            Material m = Material.fromString(parts[2]);
            nodes.add(new Vector2(x, y));
            materials.add(m);
        }

        ArrayList<GasStation> gasStations = loadGasStations(routeName, plane);
        return new Road(nodes, plane, materials, roadRadius, gasStations);
    }

    /**
     * Load a list of gas stations from a .txt file of Vector2 coordinates.
     * @param routeName The name of the route
     * @param plane The JavaFX pane to attach elements to
     * @return ArrayList of GasStation objects
     */
    public static ArrayList<GasStation> loadGasStations(String routeName, AnchorPane plane) {
        String resPath = "/gameData/Gas/" + routeName + ".txt";
        List<String> rawLines = loadLinesFromFile(resPath);
        ArrayList<String> fileLines = new ArrayList<>(rawLines);
        ArrayList<GasStation> stations = new ArrayList<>();

        for (String line : fileLines) {
            String[] parts = line.split("\\s+");
            double x = Double.parseDouble(parts[0]);
            double y = Double.parseDouble(parts[1]);
            stations.add(new GasStation(new Vector2(x, y), 200, plane));
        }
        return stations;
    }

    /**
     * Load leaderboard entries from a .txt file of names and times.
     * @param routeName The name of the route
     * @return Leaderboard object containing names and times lists
     */
    public static Leaderboard loadLeaderboard(String routeName) {
        String resPath = "/gameData/Leaderboard/" + routeName + ".txt";
        List<String> rawLines = loadLinesFromFile(resPath);
        ArrayList<String> fileLines = new ArrayList<>(rawLines);

        ArrayList<String> names = new ArrayList<>();
        ArrayList<String> reasons = new ArrayList<>();
        ArrayList<Double> times = new ArrayList<>();

        for (String line : fileLines) {
            String[] parts = line.split(LEADERBOARD_DELIMITER);
            names.add(parts[0]);
            times.add(Double.parseDouble(parts[1]));

            if (parts.length == 3) {
                reasons.add(parts[2]);
            } else {
                reasons.add("");
            }
        }
        return new Leaderboard(names, times, reasons);
    }
}
