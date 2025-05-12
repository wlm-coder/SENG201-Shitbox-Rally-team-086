package seng201.team0.services;

import seng201.team0.models.*;

import java.util.List;

/**
 * for any garage stuff that needs to carry thoughout the game,
 * it is stored here. theres also the buy item things and a couple others.
 */
public class GarageServices {
    public List<Car> carList = List.of(DataServiceController.Quatro, DataServiceController.Mirage, DataServiceController.Porche, DataServiceController.Supra, DataServiceController.Legacy);
    public List<Suspension> suspensionList = List.of(DataServiceController.rally_sus, DataServiceController.sus_street, DataServiceController.track_sus);
    public List<Fuel_tanks> fuelTanksList = List.of(DataServiceController.tank, DataServiceController.big_tank, DataServiceController.massive_tank);
    public List<Engine> engineList = List.of(DataServiceController.V6, DataServiceController.V8, DataServiceController.V10, DataServiceController.Two_Rotor, DataServiceController.Three_Rotor, DataServiceController.Four_Rotor, DataServiceController.Hybrid, DataServiceController.EE_Hybrid, DataServiceController.Max_Hybrid);
    public List<brakes> brakesList = List.of(DataServiceController.drum_brakes, DataServiceController.disc_brakes, DataServiceController.elec_brakes);
    public List<Tyres> tyresList = List.of(DataServiceController.gen_tyres, DataServiceController.off_tyres, DataServiceController.on_tyres);
    public void buyItem(Car_parts part){
        if(part.isBought()){
            DataServiceController.User.changeMoney(part.getSellPrice());
            part.sell();
        }
        else{
            if(DataServiceController.User.getMoney()- part.getBuyPrice()>=0){
                DataServiceController.User.changeMoney(-part.getBuyPrice());
                part.buy();
            }
        }
    }
    public void buyItem(Car part){
        if(part.isitBought()){
            DataServiceController.User.changeMoney(part.getSellPrice());
            part.changeBoughtState();
        }
        else{
            if(DataServiceController.User.getMoney()- part.getBuyPrice()>=0){
                DataServiceController.User.changeMoney(-part.getBuyPrice());
                part.changeBoughtState();
            }
        }
    }
    public void updateShop(){
        //increases the price of all parts to satisfy the shop updating spec
        for (Suspension suspension : suspensionList) {
            suspension.updatePart();
        }
        for (Fuel_tanks fuel_tanks : fuelTanksList) {
            fuel_tanks.updatePart();
        }
        for (Engine engine : engineList) {
            engine.updatePart();
        }
        for (brakes brakes : brakesList) {
            brakes.updatePart();
        }
        for (Tyres tyres : tyresList) {
            tyres.updatePart();
        }
        for (Car car : carList) {
            car.updatePart();
        }
    }


}
