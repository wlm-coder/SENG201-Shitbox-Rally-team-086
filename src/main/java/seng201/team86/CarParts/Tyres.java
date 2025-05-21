package seng201.team86.CarParts;

import seng201.team86.services.DataServiceController;

import java.util.List;

/**
 * Car part Brakes. has trackion modifier depending on road typefor the car
 * @author sam
 */
public class Tyres implements Car_parts{
    private final String name;
    private final String flavourtext;
    private Car linkedCar = DataServiceController.Stock_Car;
    private String image;

    private int buyPrice;
    private final int sellPrice;
    private boolean isBought;
    private final int weight;

    private final double onRoadMod;
    private final double offRoadMod;

public Tyres(String tyre_name, String flavourtext, int buyPrice, int sellPrice, int weight, double onRoadMod, double offRoadMod, String image) {
    name = tyre_name;
    this.flavourtext = flavourtext;
    this.buyPrice = buyPrice;
    this.sellPrice = sellPrice;
    this.isBought = false;
    this.weight = weight;
    this.onRoadMod = onRoadMod;
    this.offRoadMod = offRoadMod;
    this.image = image;
}

    public String getName(){return name;}
    public String getFlavourText(){return flavourtext;}
    public int getBuyPrice(){return buyPrice;}
    public int getSellPrice(){return sellPrice;}
    public boolean isBought(){return isBought;}
    public int getWeight(){return weight;}
    public void changeLinkedCar(Car car){
        linkedCar = car;}
    public Car getLinkedCar(){try{return linkedCar;}catch(NullPointerException e){return DataServiceController.Stock_Car;}}

    public double getOnRoadMod() {return onRoadMod;}
    public double getOffRoadMod() {return offRoadMod;}
public String getImage(){return image;}
    public void buy(){
        isBought = true;}
    public void sell(){
        isBought = false;}
    @Override
    public List<String> getStatString(){
        String bought = "bought: ".concat(String.valueOf(isBought));
        String car = "Is on: ".concat(String.valueOf(getLinkedCar().getCarName()));
        String weight = "weight: ".concat(String.valueOf(getWeight()));
        String on = "On road: ".concat(String.valueOf(getOnRoadMod()));
        String off = "Off road: ".concat(String.valueOf(getOffRoadMod()));
        return List.of(bought, car, weight, on, off);
    }
    public void updatePart(){
        buyPrice +=10;
    }

}
