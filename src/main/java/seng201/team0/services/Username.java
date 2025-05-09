package seng201.team0.services;

import seng201.team0.gui.DataServiceController;
import seng201.team0.models.Car;

public class Username {

    private String name;
    private int difficulty;
    private int no_of_races;
    private int current_race_number=1;
    public static Car CurrentCar = DataServiceController.Stock_Car;
    private int money;
    private int Current_map_id;
    private int Current_map_time;

    public Username( String name, int difficulty, int no_of_races){
        this.name = name;
        this.difficulty = difficulty;
        this.no_of_races = no_of_races;
        difficulty_init(difficulty);
    }
// basic return functions
    public String getName() {return name;}
    public int getDifficulty() {return difficulty;}
    public int getNo_of_races() {return no_of_races;}
    public int getCurrent_race_number() {return current_race_number;}
    public int getMoney() {return money;}
    public int getCurrent_map_id() {return Current_map_id;}
    public int getCurrent_map_time() {return Current_map_time;}
    public Car getCurrentCar() {
        return CurrentCar;}
    public void change_current_car(Car car){CurrentCar=car;}
    // more complex return function
    public void difficulty_init(int difficulty){
        if (difficulty == 1){money = 1000;}
        else if (difficulty == 2){money =500;}
        else{money =250;}
    }
    public void Change_Money(int change){money += change;}

}
