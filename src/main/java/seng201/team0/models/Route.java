package seng201.team0.models;

import seng201.team0.race.GasStation;
import seng201.team0.race.Leaderboard;
import seng201.team0.race.Road;

import java.util.ArrayList;
import java.util.List;

/**
 * how the routes are controlled. a subset of maps, they both link to the next routes and the ending points
 * use Roads to control what the rotues look like
 * @author sam
 *
 */
public class Route {
    private String routeName;
    private String routeImagePath;
    private int routeDifficulty;
    private int routeLength;
    private String routeDescription;
    private int noOfPetrolStations;
    private List<Route> nextRoutes;
    private Road routeRoad;
    private ArrayList<GasStation> gasStations;
    private Leaderboard leaderboard;

    public Route(String routeName, String routeImagePath, int routeDifficulty, int routeLength, String routeDescription, int noOfPetrolStations, List<Route> nextRoutes, Road routeRoad) {
        this.routeName = routeName;
        this.routeImagePath = routeImagePath;
        this.routeDifficulty = routeDifficulty;
        this.routeLength = routeLength;
        this.routeDescription = routeDescription;
        this.noOfPetrolStations = noOfPetrolStations;
        this.nextRoutes = nextRoutes;
        this.routeRoad = routeRoad;
    }
public String getRouteName() {return routeName;}
    public String getRouteImagePath() {return routeImagePath;}
    public int getRouteDifficulty() {return routeDifficulty;}
    public int getRouteLength() {return routeLength;}
    public String getRouteDescription() {return routeDescription;}
    public int getNoOfPetrolStations() {return noOfPetrolStations;}
    public List<Route> getNextRoutes() {return nextRoutes;}
    public Road getRouteRoad() {return routeRoad;}

}



