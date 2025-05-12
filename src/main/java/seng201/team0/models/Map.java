package seng201.team0.models;


import java.util.List;

/**
 * Class for generating a map and all associated stats
 * @author sam
 */

public class Map {
    private String mapImagePath;
    private Route firstRoute;
    private int rewardMoney;
    private String mapName;
    private String mapDifficulty;
    private int noOfEntried;
    private int noOfRoutes;
    public Map(String mapImagePath, Route firstRoute, int rewardMoney, String mapDifficulty, String mapName,int noOfEntried, int noOfRoutes){
        this.mapImagePath = mapImagePath;
        this.firstRoute = firstRoute;
        this.rewardMoney = rewardMoney;
        this.mapDifficulty = mapDifficulty;
        this.mapName = mapName;
        this.noOfEntried = noOfEntried;
        this.noOfRoutes = noOfRoutes;
    }
    public String getMapImagePath(){return mapImagePath;}
    public String getMapDifficulty(){return mapDifficulty;}
    public String getMapName(){return mapName;}
    public Route getFirstRoute(){return firstRoute;}
    public int getNoOfEntried(){return noOfEntried;}
    public int getNoOfRoutes(){return noOfRoutes;}
    public int getRewardMoney(){return rewardMoney;}
public List<String> getStatList(){
        String name = getMapName();
        String difficulty = "Difficulty: "+getMapDifficulty();
        String noOfRoutes = "Number of Routes: " + String.valueOf(getNoOfRoutes());
        String noOfEntries = "Number of Entries: "+String.valueOf(getNoOfEntried());
        String rewardMoney = "Max Reward: "+String.valueOf(getRewardMoney());
        return List.of(name,difficulty,noOfRoutes,noOfEntries,rewardMoney);
}





}



