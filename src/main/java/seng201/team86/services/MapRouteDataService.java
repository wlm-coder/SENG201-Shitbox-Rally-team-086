package seng201.team86.services;


import seng201.team86.Enums.Map;
import seng201.team86.Enums.Route;

import java.util.List;

/**
 * The MRDS controlls all of the map and route data flow so it is help in between scenes.
 * uses mainly the map and route Enums, but also makes use of the DataParser Service
 *
 */

public class MapRouteDataService {
    private static Map currentlySelectedMap;
    private static int currentStageID;

    private static Route currentlyPlayingRoute; // The route to be loaded into the map

    public static Map getCurrentlySelectedMap(){
        return currentlySelectedMap;
    }
    public static List<Route> getRouteOptions(){
        List<Route> theListOfRoutes = currentlySelectedMap.getRoutes().get(currentStageID);
        return theListOfRoutes;
    }
    public static void setCurrentMap(Map mapChoice){
        DataServiceController.User.resetTime();
        currentlySelectedMap = mapChoice;
        currentStageID = 0;
    }
    public static void selectRoute(Route choosenRoute) throws RuntimeException{
        if (getRouteOptions().contains(choosenRoute)){
            currentlyPlayingRoute = choosenRoute;
        } else {
            throw new RuntimeException("User's chosen route is not available from current selection.");
        }
    }
    public static void updateToNextStage() throws  RuntimeException{
        if (isOnLastStage()) {
            throw new RuntimeException("Cannot increment to next route when on last route");
        }
        currentStageID ++;
        currentlyPlayingRoute = null;
    }
    public static boolean isOnLastStage(){
        return (currentStageID >= 3);
    }
    public static Route getCurrentlyPlayingRoute() {
        return currentlyPlayingRoute;
    }
}
