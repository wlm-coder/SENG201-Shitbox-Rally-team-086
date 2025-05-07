package seng201.team0.gui;

import seng201.team0.models.*;

import java.util.List;
import java.util.Objects;
//public Car_parts current_Part;
//public Car current_selected_car;
//enum car_or_part {car,part}
//private car_or_part car_witcher;
public class GarageServices {
//    public void current_part(Car_parts part){
//        current_Part = part;
//        car_witcher = car_or_part.part;
//
//    }
//    public void current_car(Car car){
//        current_selected_car = car;
//        car_witcher = car_or_part.car;
//    }

    public void Money_updater(Car_parts part){
        //updates the money to the new value. if theres not enough funds it throws an error
        if (DataServiceController.User.getMoney()- part.Get_Buy_Price() <0){
            throw new RuntimeException("Not enough money");
        }
        else{DataServiceController.User.Change_Money(-part.Get_Buy_Price());}
    }
    public void Money_updater(Car part){
        //updates the money to the new value. if theres not enough funds it throws an error
        if (DataServiceController.User.getMoney()- part.getBuy_price() <0){
            throw new RuntimeException("Not enough money");
        }
        else{DataServiceController.User.Change_Money(-part.getSell_Price());}
    }




}
