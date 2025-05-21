package seng201.team86.services;

import seng201.team86.CarParts.Car;
import seng201.team86.Enums.Map;
import seng201.team86.Enums.Route;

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
    private Route currentRoute;
    private Map currentMap;
    private double currentTime;
    private String raceFinishReason; // The reason they finished the race I.E "Reached end", "Ran out of fuel", etc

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
    public Car getCurrentCar() {return currentCar;}
    public void changeCurrentCar(Car car){currentCar = car;}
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
    public void addTime(double time){currentTime += time;}
    public double getTime(){return currentTime;}
    public void resetTime(){currentTime = 0;}
    public void updateRaceNumber(){currentRaceNumber++;}

    public void setRaceFinishReason(String reason){raceFinishReason = reason;}
    public String getRaceFinishReason(){return raceFinishReason;}

}
