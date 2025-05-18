package seng201.team0.services;

import javafx.scene.layout.AnchorPane;
import seng201.team0.race.*;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class DataParserService {


    public static ArrayList<String> loadFile(String pathname) {
        ArrayList<String> fileLines = new ArrayList<String>();
        try {
            File myObj = new File(pathname);
            Scanner myReader = new Scanner(myObj);
            while (myReader.hasNextLine()) {
                String data = myReader.nextLine();
//                System.out.println(data);
                fileLines.add(data);

            }
            myReader.close();
        } catch (FileNotFoundException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }

        return fileLines;
    }

/**
 * Load a road for a route (for a map) from a .txt file of Vector2 coordinants and materials.
 * @param routeName The name of the route
 * @return A road; the road that is being loaded.
 * "src/main/resources/gameData/Roads/"+routeName+".txt"
 */

    public static Road loadRoad(String routeName, AnchorPane plane){
        ArrayList<String> fileLines = loadFile(new File("src/main/resources/gameData/Roads/"+routeName+".txt").toString());
        ArrayList<Vector2> nodes = new ArrayList<Vector2>();
        ArrayList<Material> materials = new ArrayList<Material>();
        double roadRadius = 120d;

        for (int i = 0; i<fileLines.size();i++){
            String[] splitLine = fileLines.get(i).split(" ");
            double xCoord = Integer.parseInt(splitLine[0]);
            double yCoord = Integer.parseInt(splitLine[1]);
            Material material = Material.fromString(splitLine[2]);
            nodes.add(new Vector2(xCoord, yCoord));
            materials.add(material);
        }

        ArrayList<GasStation> gasStations = loadGasStations(routeName,plane);

        return new Road(nodes,plane,materials,roadRadius,gasStations);
    }

    /**
     * Load a list of gas stations for a route (for a map) from a .txt file of Vector2 coordinants
     * @param routeName
     * @return An arraylist of gas stations.
     */
    public static ArrayList<GasStation> loadGasStations(String routeName, AnchorPane plane){
        ArrayList<String> fileLines = loadFile(new File("src/main/resources/gameData/Gas/"+routeName+".txt").toString());
        ArrayList<GasStation> gasStations = new ArrayList<GasStation>();

        for (int i = 0; i<fileLines.size();i++){
            String[] splitLine = fileLines.get(i).split(" ");
            double xCoord = Integer.parseInt(splitLine[0]);
            double yCoord = Integer.parseInt(splitLine[1]);
            gasStations.add(new GasStation(new Vector2(xCoord,yCoord),200,plane));
        }
        return gasStations;
    }

    /**
     * Load a list of names and times.
     *
     * @param routeName the name of the route
     * @return A leaderboard object containing a names list and times list.
     */
    public static Leaderboard loadLeaderboard(String routeName){
        ArrayList<String> fileLines = loadFile("src/main/resources/gameData/Gas/"+routeName+".txt");
        ArrayList<String> names = new ArrayList<String>();
        ArrayList<Double> times = new ArrayList<Double>();

        for (int i = 0; i<fileLines.size();i++){
            String[] splitLine = fileLines.get(i).split(" ");
            String name = splitLine[0];
            double time = Integer.parseInt(splitLine[1]);
            names.add(name);
            times.add(time);
        }

        return new Leaderboard(names,times);
    }
}
