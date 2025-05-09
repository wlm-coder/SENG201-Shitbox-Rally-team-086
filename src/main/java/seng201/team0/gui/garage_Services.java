package seng201.team0.gui;

import seng201.team0.models.Car;
import seng201.team0.models.Car_parts;
import seng201.team0.models.Engine;
import seng201.team0.models.Tyres;


public class garage_Services {
    public void buy_Item(Car_parts part){
        if(part.Is_Bought()){
            DataServiceController.User.Change_Money(part.Get_Sell_Price());
            part.Sell();
        }
        else{
            if(DataServiceController.User.getMoney()- part.Get_Buy_Price()>=0){
                DataServiceController.User.Change_Money(-part.Get_Buy_Price());
                part.Buy();
            }
        }
    }
    public void buy_Item(Car part){
        if(part.isit_Bought()){
            DataServiceController.User.Change_Money(part.getSell_Price());
            part.change_bought_state();
        }
        else{
            if(DataServiceController.User.getMoney()- part.getBuy_price()>=0){
                DataServiceController.User.Change_Money(-part.getBuy_price());
                part.change_bought_state();
            }
        }
    }


}
