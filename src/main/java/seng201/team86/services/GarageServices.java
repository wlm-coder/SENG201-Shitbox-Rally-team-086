package seng201.team86.services;

import seng201.team86.CarParts.*;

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
            DataServiceController.User.addMoney(part.getSellPrice());
            part.sell();
        }
        else{
            if(DataServiceController.User.getMoney()- part.getBuyPrice()>=0){
                DataServiceController.User.addMoney(-part.getBuyPrice());
                part.buy();
            }
        }
    }

    /**
     * buys and sells cars. different from car parts as it will disconnect any parts installed on the car when sold
     * @param car
     */
    public void buyItem(Car car){
        if(car.isitBought()){
            DataServiceController.User.addMoney(car.getSellPrice());
            car.changeBoughtState();
            car.changePart(DataServiceController.Stock_Tyres);
            car.changePart(DataServiceController.Stock_brakes);
            car.changePart(DataServiceController.Stock_Engine);
            car.changePart(DataServiceController.Stock_Suspension);
            car.changePart(DataServiceController.Stock_Fuel_Tanks);
        }
        else{
            if(DataServiceController.User.getMoney()- car.getBuyPrice()>=0){
                DataServiceController.User.addMoney(-car.getBuyPrice());
                car.changeBoughtState();
            }
        }
    }

    /**
     * repairs the car in the garage. if the player does not have enough money the car is not repaired
     * @param car
     */
    public void repairCar(Car car){
        if (car.getRepairCost()<DataServiceController.User.getMoney()){
            DataServiceController.User.addMoney(-car.getRepairCost());
            car.fixCar();
        }
    }

    /**
     * updates the prices in all parts of the shop after the leaderboard is shown.
     * if the player goes back to the shop from another screen it wont update
     */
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
