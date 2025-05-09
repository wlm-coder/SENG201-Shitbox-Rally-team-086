package seng201.team0.gui;

import seng201.team0.models.*;

import java.util.List;


public class garage_Services {
    public List<Car> Cars_List = List.of(DataServiceController.Quatro, DataServiceController.Mirage, DataServiceController.Porche, DataServiceController.Supra, DataServiceController.Legacy);
    public List<Suspension> Suspension_List = List.of(DataServiceController.rally_sus, DataServiceController.sus_street, DataServiceController.track_sus);
    public List<Fuel_tanks> Fuel_tanks_list = List.of(DataServiceController.tank, DataServiceController.big_tank, DataServiceController.massive_tank);
    public List<Engine> Engine_List = List.of(DataServiceController.V6, DataServiceController.V8, DataServiceController.V10, DataServiceController.Two_Rotor, DataServiceController.Three_Rotor, DataServiceController.Four_Rotor, DataServiceController.Hybrid, DataServiceController.EE_Hybrid, DataServiceController.Max_Hybrid);
    public List<brakes> Brakes_list = List.of(DataServiceController.drum_brakes, DataServiceController.disc_brakes, DataServiceController.elec_brakes);
    public List<Tyres> Tyres_list = List.of(DataServiceController.gen_tyres, DataServiceController.off_tyres, DataServiceController.on_tyres);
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
    public void updateShop(){
        //increases the price of all parts to satisfy the shop updating spec
        for (Suspension suspension : Suspension_List) {
            suspension.updatePart();
        }
        for (Fuel_tanks fuel_tanks : Fuel_tanks_list) {
            fuel_tanks.updatePart();
        }
        for (Engine engine : Engine_List) {
            engine.updatePart();
        }
        for (brakes brakes : Brakes_list) {
            brakes.updatePart();
        }
        for (Tyres tyres : Tyres_list) {
            tyres.updatePart();
        }
        for (Car car : Cars_List) {
            car.updatePart();
        }
    }


}
