package seng201.team0.models;

import javafx.scene.image.Image;

import java.util.List;

public interface Car_parts {
    public String Get_Name();
    String Get_image();
    String Get_Flavour_Text();
    int Get_Buy_Price();
    int Get_Sell_Price();
    int Get_Weight();
    boolean Is_Bought();
    void Buy();
    void Sell();
    void Change_Linked_car(Car car);
    Car Get_Linked_car();
    public List<String> get_stat_string();
    void updatePart();



}

