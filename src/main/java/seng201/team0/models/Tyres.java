package seng201.team0.models;

import javafx.scene.image.Image;
import seng201.team0.gui.DataServiceController;

import java.util.List;

public class Tyres implements Car_parts{
    private final String name;
    private final String flavourtext;
    private Car Linked_car = DataServiceController.Stock_Car;
    private String image;

    private int buy_price;
    private final int sell_price;
    private boolean is_bought;
    private final int weight;

    private final float on_road_mod;
    private final float off_road_mod;

public Tyres(String tyre_name, String flavourtext, int buy_price, int sell_price, int weight, float on_road_mod, float off_road_mod, String image) {
    name = tyre_name;
    this.flavourtext = flavourtext;
    this.buy_price = buy_price;
    this.sell_price = sell_price;
    this.is_bought = false;
    this.weight = weight;
    this.on_road_mod = on_road_mod;
    this.off_road_mod = off_road_mod;
    this.image = image;
}

    public String Get_Name(){return name;}
    public String Get_Flavour_Text(){return flavourtext;}
    public int Get_Buy_Price(){return buy_price;}
    public int Get_Sell_Price(){return sell_price;}
    public boolean Is_Bought(){return is_bought;}
    public int Get_Weight(){return weight;}
    public void Change_Linked_car(Car car){Linked_car = car;}
    public Car Get_Linked_car(){try{return Linked_car;}catch(NullPointerException e){return DataServiceController.Stock_Car;}}

    public float Get_on_road_mod() {return on_road_mod;}
    public float Get_off_road_mod() {return off_road_mod;}
public String Get_image(){return image;}
    public void Buy(){is_bought = true;}
    public void Sell(){is_bought = false;}
    @Override
    public List<String> get_stat_string(){
        String bought = "bought: ".concat(String.valueOf(is_bought));
        String car = "Is on: ".concat(String.valueOf(Get_Linked_car().getCarname()));
        String weight = "weight: ".concat(String.valueOf(Get_Weight()));
        String on = "On road: ".concat(String.valueOf(Get_on_road_mod()));
        String off = "Off road: ".concat(String.valueOf(Get_off_road_mod()));
        return List.of(bought, car, weight, on, off);
    }
    public void updatePart(){
        buy_price+=10;
    }

}
