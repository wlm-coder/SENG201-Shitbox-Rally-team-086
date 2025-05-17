package seng201.team0.services;

import seng201.team0.models.Car;
import seng201.team0.models.Map;
import seng201.team0.models.Route;

/**
 * Username stores all of the users information instead of in the DSC
 * this is because while the DSC stores all data, it points to whatever it needs
 * to make things tidy
 */

public class Username {

    private String name;
    private int difficulty;
    private int noOfRaces;
    private int currentRaceNumber =1;
    public static Car currentCar = DataServiceController.Stock_Car;
    private int money;
    private int currentMapId;
    private int currentMapTime;
    private Route currentRoute;
    private Map currentMap;


    public Username( String name, int difficulty, int noOfRaces){
        this.name = name;
        this.difficulty = difficulty;
        this.noOfRaces = noOfRaces;
        difficulty_init(difficulty);
    }

    // basic return functions
    public String getName() {return name;}
    public int getDifficulty() {return difficulty;}
    public int getNoOfRaces() {return noOfRaces;}
    public int getCurrentRaceNumber() {return currentRaceNumber;}
    public int getMoney() {return money;}
    public int getCurrentMapId() {return currentMapId;}
    public int getCurrentMapTime() {return currentMapTime;}
    public Car getCurrentCar() {
        return currentCar;}
    public void changeCurrentCar(Car car){
        currentCar =car;}
    // more complex return function
    public void difficulty_init(int difficulty){
        if (difficulty == 1){money = 1000;}
        else if (difficulty == 2){money =500;}
        else if (difficulty == 4){money =10000;}
        else{money =250;}
    }
    public void addMoney(int change){money += change;}
    public void changeCurrentMap(Map map){currentMap = map;}
    public void changeCurrentRoute(Route route){currentRoute = route;}
    public Map getCurrentMap(){return currentMap;}
    public Route getCurrentRoute(){return currentRoute;}

}
