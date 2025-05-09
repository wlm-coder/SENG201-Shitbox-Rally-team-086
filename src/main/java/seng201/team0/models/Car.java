package seng201.team0.models;

import seng201.team0.gui.DataServiceController;
import seng201.team0.services.Username;

import java.util.List;

public class Car {
    // internal(non linked) numbers
    private final String Carname;
    private final float BaseSpeed;
    private final float BaseHandling;
    private final float base_Off_road;
    private final float base_On_road;
    private final int Base_Fuel_tank_size;
    private final float Base_reliability;
    private final int Base_weight;
    private float Current_fuel;
    //linked parts
    private Engine Installed_engine;
    private Tyres Installed_tyres;
    private Fuel_tanks Installed_fueltanks;
    private Suspension Installed_Suspension;
    private brakes Installed_brakes;
    // important stuff for the garage
    private boolean Is_Bought;
    private int Buy_price;
    private final int Sell_Price;
    private final String Flavour_text;
    private final String Image_path;

    //init
    public Car(String Carname, String Flavour_text, float BaseSpeed, float BaseHandling, float base_Off_road, float base_On_road,
               int Base_Fuel_tank_size,float Base_reliability,int Base_weight, int Buy_price, int Sell_Price, String Image_path) {
        //basic parts
        this.Carname = Carname;
        this.Flavour_text = Flavour_text;
        this.BaseSpeed = BaseSpeed;
        this.BaseHandling = BaseHandling;
        this.base_Off_road = base_Off_road;
        this.base_On_road = base_On_road;
        this.Base_Fuel_tank_size = Base_Fuel_tank_size;
        this.Base_reliability = Base_reliability;
        this.Base_weight = Base_weight;
        this.Buy_price = Buy_price;
        this.Sell_Price = Sell_Price;
        this.Image_path = Image_path;
        //linking "stock" parts for the car

        Installed_engine = DataServiceController.Stock_Engine;
        Installed_Suspension= DataServiceController.Stock_Suspension;
        Installed_tyres= DataServiceController.Stock_Tyres;
        Installed_fueltanks= DataServiceController.Stock_Fuel_Tanks;
        Installed_brakes = DataServiceController.Stock_brakes;
        Is_Bought=false;
    }

    // basic returns
    public String getCarname() {try{return Carname;}catch (NullPointerException e){return "No car";}}
    public float getBaseSpeed() {return BaseSpeed;}
    public float getBaseHandling() {return BaseHandling;}
    public float getBase_Off_road() {return base_Off_road;}
    public float getBase_On_road() {return base_On_road;}
    public int getBase_Fuel_tank_size() {return Base_Fuel_tank_size;}
    public float getBase_reliability() {return Base_reliability;}
    public int getBase_weight() {return Base_weight;}
    public String getImage_path() {return Image_path;}
    //garage returns
    public boolean isit_Bought() {return Is_Bought;}
    public int getBuy_price() {return Buy_price;}
    public int getSell_Price() {return Sell_Price;}
    public String getFlavour_text() {return Flavour_text;}
// complex part returns
    public String getInstalled_engine(){return Installed_engine.Get_Name();}
    public String getInstalled_tyres(){return Installed_tyres.Get_Name();}
    public String getInstalled_fueltanks(){return Installed_fueltanks.Get_Name();}
    public String getInstalled_suspension(){return Installed_Suspension.Get_Name();}
    public String getInstalled_brakes(){return Installed_brakes.Get_Name();}
//car final stat returns
    public float get_final_max_speed(){
        return (BaseSpeed*Installed_engine.Get_Speed_Mod());
    }
    public float get_final_max_accel(){
        return (Installed_engine.Get_Accel_Mod());
    }
    public int get_final_max_weight(){
        int max_weight = Base_weight+Installed_engine.Get_Weight()+Installed_brakes.Get_Weight()+Installed_fueltanks.Get_Weight()+Installed_tyres.Get_Weight()+Installed_Suspension.Get_Weight();
        return max_weight;}

    public float get_final_off_road(){
        return getBase_Off_road()*Installed_tyres.Get_off_road_mod();
    }
    public float get_final_on_road(){
        return getBase_On_road()*Installed_tyres.Get_on_road_mod();
    }
public int get_final_fuel_tank_size(){
        return Base_Fuel_tank_size +Installed_fueltanks.Get_Fuel_Add();
}
public float get_final_handling(){
        return getBaseHandling()*Installed_Suspension.Get_Handling_Mod();
}
public float get_braking(){
        return Installed_brakes.get_decel_mod();
}
// changable things
    public void change_fuel_amounnt(float amount){
        Current_fuel+=amount;
        if (Current_fuel<=0){
            throw new GameOver("fuel is below zero, end race");
        }
    }
    public void change_bought_state(){
        //changes if its bought or not
        if (!isit_Bought()){Is_Bought=true;}
        else{Is_Bought=false;}
    }
    public void change_part(Engine part){
        Installed_engine.Change_Linked_car(DataServiceController.Stock_Car);
        Installed_engine= (Engine) part;
        Installed_engine.Change_Linked_car(Username.CurrentCar);}
    public void change_part(Suspension part){
        Installed_Suspension.Change_Linked_car(DataServiceController.Stock_Car);Installed_Suspension=  part; Installed_Suspension.Change_Linked_car(Username.CurrentCar);}
    public void change_part(Tyres part){
        Installed_tyres.Change_Linked_car(DataServiceController.Stock_Car);Installed_tyres=  part; Installed_tyres.Change_Linked_car(Username.CurrentCar);}
    public void change_part(Fuel_tanks part){
        Installed_fueltanks.Change_Linked_car(DataServiceController.Stock_Car);Installed_fueltanks=  part; Installed_fueltanks.Change_Linked_car(Username.CurrentCar);}
    public void change_part(brakes part){
        Installed_brakes.Change_Linked_car(DataServiceController.Stock_Car);Installed_brakes=  part; Installed_brakes.Change_Linked_car(Username.CurrentCar);}
// returning the final stats as a list for the garage
    public List<String> get_stat_string(){
        String owned = "Owned: ".concat(String.valueOf(isit_Bought()));
        String weight = "weight: ".concat(String.valueOf(get_final_max_weight()));
        String Handling = "Handling: ".concat(String.valueOf(get_final_handling()));
        String fuel = "Tank size: ".concat(String.valueOf(get_final_fuel_tank_size()));
        String speed = "Max Speed: ".concat(String.valueOf(get_final_max_speed()));
        String accel = "Acceleration: ".concat(String.valueOf(get_final_max_accel()));
        String brakes = "Braking: ".concat(String.valueOf(get_braking()));
        String reliability = "Reliablility ".concat(String.valueOf(getBase_reliability()));
        String on_road = "On road: ".concat(String.valueOf(get_final_on_road()));
        String off_road = "Off road: ".concat(String.valueOf(get_final_off_road()));
        return List.of(owned,weight,Handling,fuel,speed,accel,brakes,reliability,on_road,off_road);


    }
    public void updatePart(){
        Buy_price+=10;
    }

}
