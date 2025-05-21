package seng201.team86.CarParts;

import seng201.team86.services.DataServiceController;
import seng201.team86.services.Username;

import java.util.List;

/**
 * Car deals with all of the car bits in both the garage and the race. parts directly affect stats in multiple ways, and are doubly linked to the car
 * due to car being slighly different to car parts, car does not interface with cap parts
 * this and car parts is technically code debt as we did his before we properly figured out we could do all of this with enums
 * @author sam
 */
public class Car {
    // internal(non linked) numbers
    private final String carName;
    private final double baseSpeed;
    private final double baseHandling;
    private final double baseOffRoad;
    private final double baseOnRoad;
    private final int baseFuelTankSize;
    private final double baseReliability;
    private final int baseWeight;
    private double currentFuel;
    //linked parts
    private Engine installedEngine;
    private Tyres installedTyres;
    private Fuel_tanks installedFueltanks;
    private Suspension installedSuspension;
    private brakes installedBrakes;
    // important stuff for the garage
    private boolean isBought;
    private int buyPrice;
    private final int sellPrice;
    private final String flavourText;
    private final String imagePath;
    private final String topImagePath;
    private boolean isBroken = false;

    //init

    /**
     * All of the inital stats of the car before it is upgraded
     * @param carName
     * @param flavourText
     * @param BaseSpeed
     * @param BaseHandling
     * @param baseOffRoad
     * @param baseOnRoad
     * @param baseFuelTankSize
     * @param baseReliability
     * @param baseWeight
     * @param buyPrice
     * @param sellPrice
     * @param imagePath
     * @param topImagePath
     */
    public Car(String carName, String flavourText, double BaseSpeed, double BaseHandling, double baseOffRoad, double baseOnRoad,
               int baseFuelTankSize, double baseReliability, int baseWeight, int buyPrice, int sellPrice, String imagePath, String topImagePath) {
        //basic parts
        this.carName = carName;
        this.flavourText = flavourText;
        this.baseSpeed = BaseSpeed;
        this.baseHandling = BaseHandling;
        this.baseOffRoad = baseOffRoad;
        this.baseOnRoad = baseOnRoad;
        this.baseFuelTankSize = baseFuelTankSize;
        this.baseReliability = baseReliability;
        this.baseWeight = baseWeight;
        this.buyPrice = buyPrice;
        this.sellPrice = sellPrice;
        this.imagePath = imagePath;
        this.topImagePath = topImagePath;
        //linking "stock" parts for the car

        installedEngine = DataServiceController.Stock_Engine;
        installedSuspension = DataServiceController.Stock_Suspension;
        installedTyres = DataServiceController.Stock_Tyres;
        installedFueltanks = DataServiceController.Stock_Fuel_Tanks;
        installedBrakes = DataServiceController.Stock_brakes;
        isBought =false;
    }

    // basic returns
    public String getCarName() {try{return carName;}catch (NullPointerException e){return "No car";}}
    public double getBaseSpeed() {return baseSpeed;}
    public double getBaseHandling() {return baseHandling;}
    public double getBaseOffRoad() {return baseOffRoad;}
    public double getBaseOnRoad() {return baseOnRoad;}
    public int getBaseFuelTankSize() {return baseFuelTankSize;}
    public double getBaseReliability() {return baseReliability;}
    public int getBaseWeight() {return baseWeight;}
    public String getImagePath() {return imagePath;}
    public String getTopImagePath(){return topImagePath;}
    //garage returns
    public boolean isitBought() {return isBought;}
    public int getBuyPrice() {return buyPrice;}
    public int getSellPrice() {return sellPrice;}
    public String getFlavourText() {return flavourText;}
    public void breakDownCar(){isBroken = true;}
    public void fixCar(){isBroken = false;}
    public Boolean isBroken() {return isBroken;}
// complex part returns
    public String getInstalledEngine(){return installedEngine.getName();}
    public String getInstalledTyres(){return installedTyres.getName();}
    public String getInstalledFueltanks(){return installedFueltanks.getName();}
    public String getInstalled_suspension(){return installedSuspension.getName();}
    public String getInstalledBrakes(){return installedBrakes.getName();}
//car final stat returns
    public int getRepairCost(){return buyPrice/4;}
    public double getFinalMaxSpeed(){
        return ((baseSpeed * installedEngine.getSpeedMod())/2);
    }
    public double getFinalMaxAccel(){
        return (installedEngine.getAccelMod());
    }
    public int getFinalMaxWeight(){
        int max_weight = baseWeight + installedEngine.getWeight()+ installedBrakes.getWeight()+ installedFueltanks.getWeight()+ installedTyres.getWeight()+ installedSuspension.getWeight();
        return max_weight;}

    public double getFinalOffRoad(){
        return getBaseOffRoad()* installedTyres.getOffRoadMod();
    }
    public double getFinalOnRoad(){
        return getBaseOnRoad()* installedTyres.getOnRoadMod();
    }
public int getFinalFuelTankSize(){
        return baseFuelTankSize + installedFueltanks.getFuelAdd();
}
public double getFuelEfficiency(){
        return installedEngine.getFuelConMod();
}
public double getFinalHandling(){
        return getBaseHandling()* installedSuspension.getHandlingMod();
}
public double getBraking(){
        return installedBrakes.getDecelMod();
}
// changable things
    public void change_fuel_amounnt(double amount){
        currentFuel +=amount;
        if (currentFuel <=0){
            throw new GameOver("fuel is below zero, end race");
        }
    }
    public void changeBoughtState(){
        //changes if its bought or not
        if (!isitBought()){
            isBought =true;}
        else{
            isBought =false;}
    }
    public void changePart(Engine part){
        installedEngine.changeLinkedCar(DataServiceController.Stock_Car);
        installedEngine = (Engine) part;
        installedEngine.changeLinkedCar(Username.currentCar);}
    public void changePart(Suspension part){
        installedSuspension.changeLinkedCar(DataServiceController.Stock_Car);
        installedSuspension =  part; installedSuspension.changeLinkedCar(Username.currentCar);}
    public void changePart(Tyres part){
        installedTyres.changeLinkedCar(DataServiceController.Stock_Car);
        installedTyres =  part; installedTyres.changeLinkedCar(Username.currentCar);}
    public void changePart(Fuel_tanks part){
        installedFueltanks.changeLinkedCar(DataServiceController.Stock_Car);
        installedFueltanks =  part; installedFueltanks.changeLinkedCar(Username.currentCar);}
    public void changePart(brakes part){
        installedBrakes.changeLinkedCar(DataServiceController.Stock_Car);
        installedBrakes =  part; installedBrakes.changeLinkedCar(Username.currentCar);}

    /**
     * Returns a list of Strings for the garages Listview of stats
     * a lot cleaner than a bunch of labels GUI side
     * @author sam
     * @return List
     */
    public List<String> getStatString(){
        String owned = "Owned: ".concat(String.valueOf(isitBought()));
        String weight = "weight: ".concat(String.valueOf(getFinalMaxWeight()));
        String Handling = "Handling: ".concat(String.valueOf(getFinalHandling()));
        String fuel = "Tank size: ".concat(String.valueOf(getFinalFuelTankSize()));
        String speed = "Max Speed: ".concat(String.valueOf(getFinalMaxSpeed()));
        String accel = "Acceleration: ".concat(String.valueOf(getFinalMaxAccel()));
        String brakes = "Braking: ".concat(String.valueOf(getBraking()));
        String reliability = "Reliablility ".concat(String.valueOf(getBaseReliability()));
        String on_road = "On road: ".concat(String.valueOf(getFinalOnRoad()));
        String off_road = "Off road: ".concat(String.valueOf(getFinalOffRoad()));
        String range = "Range: ".concat(String.valueOf(getFinalFuelTankSize()*installedEngine.getFuelConMod())+" KM");
        return List.of(owned,weight,Handling,fuel,range,speed,accel,brakes,reliability,on_road,off_road);


    }
    public void updatePart(){
        buyPrice +=10;
    }

}
