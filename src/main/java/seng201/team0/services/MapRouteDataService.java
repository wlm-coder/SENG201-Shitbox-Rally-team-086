package seng201.team0.services;


import java.util.List;

public class MapRouteDataService {
    private static Map currentlySelectedMap;
    private static List<Route> currentlySelectedRoutes;
    private static int currentRouteID;

    public static Map getCurrentlySelectedMap(){
        return currentlySelectedMap;
    }
    public static Route getCurrentlySelectedRoute(){
        return currentlySelectedRoutes.get(currentRouteID);
    }
    public static int getCurrentRouteID(){
        return currentRouteID;
    }

    public static void setCurrentMap(Map mapChoice){
        currentlySelectedMap = mapChoice;
    }

    public static void setCurrentRoutes(List<Route> routeChoices){
        currentlySelectedRoutes = routeChoices;
        currentRouteID = 0;
    }

    public static void updateToNextRoute() throws  RuntimeException{
        if (isOnLastRoute()) {
            throw new RuntimeException("Cannot increment to next route when on last route");
        }
        currentRouteID += 1;
    }

    public static boolean isOnLastRoute(){
        return (currentRouteID >= currentlySelectedRoutes.size()-1);
    }
}
