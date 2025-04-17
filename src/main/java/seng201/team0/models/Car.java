package seng201.team0.models;
public class Car {
    // internal(non linked) numbers
    private final String Carname;
    private final long BaseSpeed;
    private final long BaseHandling;
    private final long base_Off_road;
    private final long base_On_road;
    private final int Base_Fuel_tank_size;
    private final long Base_reliability;
    private final int Base_weight;
    //linked parts
    private Engine Installed_engine;
    private Tyres Installed_tyres;
    private Fuel_tanks Installed_fueltanks;
    private Suspension Installed_Suspension;
    private brakes Installed_brakes;
    // important stuff for the garage
    private boolean Is_Bought;
    private final int Buy_price;
    private final int Sell_Price;
    private final String Flavour_text;

    //init
    public Car(String Carname, String Flavour_text, long BaseSpeed, long BaseHandling, long base_Off_road, long base_On_road,
               int Base_Fuel_tank_size,long Base_reliability,int Base_weight, int Buy_price, int Sell_Price) {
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
        //creating "stock" parts for the car
        String base_flavour_text= "Stock part of "+ Carname;
        Installed_engine = new Engine(("stock "+Carname+" Engine"), base_flavour_text, 0,0,50,1,1,1);
        Installed_Suspension= new Suspension(("stock "+Carname+" Suspension"), base_flavour_text, 0,0,0,1);
        Installed_tyres= new Tyres(("stock "+Carname+" Tyres"), base_flavour_text,0,0,0,1,1);
        Installed_fueltanks= new Fuel_tanks(("stock "+Carname+" Tyres"), base_flavour_text,0,0,0,0);
        Installed_brakes = new brakes(("stock "+Carname+" Brakes"), base_flavour_text,0,0,0,1);
        Is_Bought=false;
    }

    // basic returns
    public String getCarname() {return Carname;}
    public long getBaseSpeed() {return BaseSpeed;}
    public long getBaseHandling() {return BaseHandling;}
    public long getBase_Off_road() {return base_Off_road;}
    public long getBase_On_road() {return base_On_road;}
    public int getBase_Fuel_tank_size() {return Base_Fuel_tank_size;}
    public long getBase_reliability() {return Base_reliability;}
    public int getBase_weight() {return Base_weight;}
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
    public long get_final_max_speed(){
        return (BaseSpeed*Installed_engine.Get_Speed_Mod());
    }
    public long get_final_max_accel(){
        return (Installed_engine.Get_Accel_Mod());
    }
    public int get_final_max_weight(){
        int max_weight = Base_weight+Installed_engine.Get_Weight()+Installed_brakes.Get_Weight()+Installed_fueltanks.Get_Weight()+Installed_tyres.Get_Weight()+Installed_Suspension.Get_Weight();
        return max_weight;}

    public long get_final_off_road(){
        return getBase_Off_road()*Installed_tyres.Get_off_road_mod();
    }
    public long get_final_on_road(){
        return getBase_On_road()*Installed_tyres.Get_on_road_mod();
    }
public int get_final_fuel_tank_size(){
        return Base_Fuel_tank_size +Installed_fueltanks.Get_Fuel_Add();
}
public long get_final_handling(){
        return getBaseHandling()*Installed_Suspension.Get_Handling_Mod();
}
public long get_braking(){
        return Installed_brakes.get_decel_mod();
}
// changable things
    public void change_bought_state(){
        //changes if its bought or not
        if (!isit_Bought()){Is_Bought=true;}
        else{Is_Bought=false;}
    }
    public void change_part(int partID, Car_parts part){
        // ID keys:1-Engine, 2-Tyres, 3-Fuel tanks, 4-Suspension, 5-Brakes. use this to change out a part on a car. if remove is used put the "stock" part in the input
        if (partID==1){Installed_engine.Change_Linked_car(null);Installed_engine= (Engine) part; Installed_engine.Change_Linked_car(Username.CurrentCar);}
        else if (partID==2){Installed_tyres.Change_Linked_car(null);Installed_tyres= (Tyres) part; Installed_tyres.Change_Linked_car(Username.CurrentCar);}
        else if (partID==3){Installed_fueltanks.Change_Linked_car(null);Installed_fueltanks= (Fuel_tanks) part; Installed_fueltanks.Change_Linked_car(Username.CurrentCar);}
        else if (partID==4){Installed_Suspension.Change_Linked_car(null);Installed_Suspension= (Suspension) part; Installed_Suspension.Change_Linked_car(Username.CurrentCar);}
        else if (partID==5){Installed_brakes.Change_Linked_car(null);Installed_brakes= (brakes) part; Installed_brakes.Change_Linked_car(Username.CurrentCar);}
    }


}
