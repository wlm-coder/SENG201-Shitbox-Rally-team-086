package seng201.team86.CarParts;

import seng201.team86.services.DataServiceController;

import java.util.List;

/**
 * Car part fuel tank. has added fuel modifier for the car
 * @author sam
 */
public class Fuel_tanks implements Car_parts{
    private final String name;
    private final String flavourtext;
    private Car linkedCar = DataServiceController.Stock_Car;
    private String image;

    private int buyPrice;
    private final int sellPrice;
    private boolean isBought = false;
    private final int weight;

    private final int fuelAdd;

    public Fuel_tanks(String tyre_name, String flavourtext, int buyPrice, int sellPrice, int weight, int fuelAdd, String image) {
        name = tyre_name;
        this.flavourtext = flavourtext;
        this.buyPrice = buyPrice;
        this.sellPrice = sellPrice;
        this.isBought = false;
        this.weight = weight;
this.image = image;
        this.fuelAdd = fuelAdd;
    }

    public String getName(){return name;}
    public String getFlavourText(){return flavourtext;}
    public int getBuyPrice(){return buyPrice;}
    public int getSellPrice(){return sellPrice;}
    public boolean isBought(){return isBought;}
    public int getWeight(){return weight;}
 public int getFuelAdd(){return fuelAdd;}
    public void changeLinkedCar(Car car){
        linkedCar = car;}
public String getImage(){return image;}
    public void buy(){
        isBought = true;}
    public void sell(){
        isBought = false;}
    public Car getLinkedCar(){try{return linkedCar;}catch(NullPointerException e){return DataServiceController.Stock_Car;}}
    @Override
    public List<String> getStatString(){
        String bought = "bought: ".concat(String.valueOf(isBought));
        String car = "Is on: ".concat(String.valueOf(getLinkedCar().getCarName()));
        String weight = "weight: ".concat(String.valueOf(getWeight()));
        String fuel = "Extra fuel: ".concat(String.valueOf(getFuelAdd()));
        return List.of(bought, car, weight, fuel);
    }
    public void updatePart(){
        buyPrice +=10;
    }
}
