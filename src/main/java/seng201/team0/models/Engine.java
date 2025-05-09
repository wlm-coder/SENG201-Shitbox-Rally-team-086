package seng201.team0.models;

import javafx.scene.image.Image;
import seng201.team0.gui.DataServiceController;

import java.util.List;

public class Engine implements Car_parts{
    private final String name;
    private final String flavourtext;
    private Car Linked_car = DataServiceController.Stock_Car;
    private String Image;

    private int buy_price;
    private final int sell_price;
    private boolean is_bought = false;
    private final int weight;

    private final float Accel_Mod;
    private final float Fuel_con_mod;
    private final int Speed_mod;

    public Engine( String name, String flavourtext, int buy_price, int sell_price, int weight, float Accel_Mod, float Fuel_con_mod, int Speed_mod, String Image) {
        this.name = name;
        this.flavourtext = flavourtext;
        this.buy_price = buy_price;
        this.sell_price = sell_price;
        this.weight = weight;
        this.Accel_Mod = Accel_Mod;
        this.Fuel_con_mod = Fuel_con_mod;
        this.Speed_mod = Speed_mod;
    this.Image = Image;
    }



    public String Get_Name(){return name;}
    public String Get_Flavour_Text(){return flavourtext;}
    public int Get_Buy_Price(){return buy_price;}
    public int Get_Sell_Price(){return sell_price;}
    public boolean Is_Bought(){return is_bought;}
    public int Get_Weight(){return weight;}
public String Get_image(){return Image;}

 public float Get_Accel_Mod(){return Accel_Mod;}
    public float Get_Fuel_con_Mod(){return Fuel_con_mod;}
    public int Get_Speed_Mod(){return Speed_mod;}
    public void Change_Linked_car(Car car){Linked_car = car;}
    public void Buy(){is_bought = true;}
    public void Sell(){is_bought = false;}
    public Car Get_Linked_car(){return Linked_car;}
    @Override
    public List<String> get_stat_string(){
        String bought = "bought: ".concat(String.valueOf(is_bought));
        String car = "Is on: ".concat(String.valueOf(Get_Linked_car().getCarname()));

        String weight = "weight: ".concat(String.valueOf(Get_Weight()));
        String speed = "Horsepower: ".concat(String.valueOf(Get_Speed_Mod()));
        String fuel = "Fuel Efficiency: ".concat(String.valueOf(Get_Fuel_con_Mod()));
        String accel = "Acceleration: ".concat(String.valueOf(Get_Accel_Mod()));
        return List.of(bought, car, weight, speed, fuel, accel);
    }
    public void updatePart(){
        buy_price+=10;
    }


}
