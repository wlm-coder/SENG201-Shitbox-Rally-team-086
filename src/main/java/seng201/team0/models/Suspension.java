package seng201.team0.models;

import javafx.scene.image.Image;
import seng201.team0.gui.DataServiceController;

import java.util.List;

public class Suspension implements Car_parts{
    private final String name;
    private final String flavourtext;
    private Car Linked_car = DataServiceController.Stock_Car;
    private String image;

    private int buy_price;
    private final int sell_price;
    private boolean is_bought;
    private final int weight;

    private final float Handling_mod;

    public Suspension(String tyre_name, String flavourtext, int buy_price, int sell_price, int weight, float handling_mod, String image) {
        name = tyre_name;
        this.flavourtext = flavourtext;
        this.buy_price = buy_price;
        this.sell_price = sell_price;
        this.is_bought = false;
        this.weight = weight;
        this.Handling_mod = handling_mod;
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
    public String Get_image(){return image;}

    public float Get_Handling_Mod(){return Handling_mod;}
    public void Buy(){is_bought = true;}
    public void Sell(){is_bought = false;}
    @Override
    public List<String> get_stat_string(){
        String bought = "bought: ".concat(String.valueOf(is_bought));
        String car = "Is on: ".concat(String.valueOf(Get_Linked_car().getCarname()));
        String weight = "weight: ".concat(String.valueOf(Get_Weight()));
        String decel = "Handling: ".concat(String.valueOf(Get_Handling_Mod()));
        return List.of(bought, car, weight, decel);
    }
    public void updatePart(){
        buy_price+=10;
    }
}
