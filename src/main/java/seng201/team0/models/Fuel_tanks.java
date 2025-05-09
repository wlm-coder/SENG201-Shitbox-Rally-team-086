package seng201.team0.models;

import javafx.scene.image.Image;
import seng201.team0.gui.DataServiceController;

import java.util.List;

public class Fuel_tanks implements Car_parts{
    private final String name;
    private final String flavourtext;
    private Car Linked_car = DataServiceController.Stock_Car;
    private String image;

    private int buy_price;
    private final int sell_price;
    private boolean is_bought = false;
    private final int weight;

    private final int fuel_add;

    public Fuel_tanks(String tyre_name, String flavourtext, int buy_price, int sell_price, int weight, int fuel_add, String image) {
        name = tyre_name;
        this.flavourtext = flavourtext;
        this.buy_price = buy_price;
        this.sell_price = sell_price;
        this.is_bought = false;
        this.weight = weight;
this.image = image;
        this.fuel_add= fuel_add;
    }

    public String Get_Name(){return name;}
    public String Get_Flavour_Text(){return flavourtext;}
    public int Get_Buy_Price(){return buy_price;}
    public int Get_Sell_Price(){return sell_price;}
    public boolean Is_Bought(){return is_bought;}
    public int Get_Weight(){return weight;}
 public int Get_Fuel_Add(){return fuel_add;}
    public void Change_Linked_car(Car car){Linked_car = car;}
public String Get_image(){return image;}
    public void Buy(){is_bought = true;}
    public void Sell(){is_bought = false;}
    public Car Get_Linked_car(){try{return Linked_car;}catch(NullPointerException e){return DataServiceController.Stock_Car;}}
    @Override
    public List<String> get_stat_string(){
        String bought = "bought: ".concat(String.valueOf(is_bought));
        String car = "Is on: ".concat(String.valueOf(Get_Linked_car().getCarname()));
        String weight = "weight: ".concat(String.valueOf(Get_Weight()));
        String fuel = "Extra fuel: ".concat(String.valueOf(Get_Fuel_Add()));
        return List.of(bought, car, weight, fuel);
    }
    public void updatePart(){
        buy_price+=10;
    }
}
