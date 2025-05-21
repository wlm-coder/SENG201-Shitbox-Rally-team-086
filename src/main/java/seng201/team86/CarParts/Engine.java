package seng201.team86.CarParts;

import seng201.team86.services.DataServiceController;

import java.util.List;

/**
 * Car part Engine. has accel, max speed, fuel economy associated with it
 * @author sam
 */
public class Engine implements Car_parts{
    private final String name;
    private final String flavourtext;
    private Car linkedCar = DataServiceController.Stock_Car;
    private String Image;

    private int buyPrice;
    private final int sellPrice;
    private boolean isBought = false;
    private final int weight;

    private final double accelMod;
    private final double fuelConMod;
    private final double speedMod;

    public Engine(String name, String flavourtext, int buyPrice, int sellPrice, int weight, double accelMod, double fuelConMod, double speedMod, String Image) {
        this.name = name;
        this.flavourtext = flavourtext;
        this.buyPrice = buyPrice;
        this.sellPrice = sellPrice;
        this.weight = weight;
        this.accelMod = accelMod;
        this.fuelConMod = fuelConMod;
        this.speedMod = speedMod;
    this.Image = Image;
    }



    public String getName(){return name;}
    public String getFlavourText(){return flavourtext;}
    public int getBuyPrice(){return buyPrice;}
    public int getSellPrice(){return sellPrice;}
    public boolean isBought(){return isBought;}
    public int getWeight(){return weight;}
public String getImage(){return Image;}

 public double getAccelMod(){return accelMod;}
    public double getFuelConMod(){return fuelConMod;}
    public double getSpeedMod(){return speedMod;}
    public void changeLinkedCar(Car car){
        linkedCar = car;}
    public void buy(){
        isBought = true;}
    public void sell(){
        isBought = false;}
    public Car getLinkedCar(){return linkedCar;}
    @Override
    public List<String> getStatString(){
        String bought = "bought: ".concat(String.valueOf(isBought));
        String car = "Is on: ".concat(String.valueOf(getLinkedCar().getCarName()));

        String weight = "weight: ".concat(String.valueOf(getWeight()));
        String speed = "Horsepower: ".concat(String.valueOf(getSpeedMod()));
        String fuel = "Fuel Efficiency: ".concat(String.valueOf(getFuelConMod()));
        String accel = "Acceleration: ".concat(String.valueOf(getAccelMod()));
        return List.of(bought, car, weight, speed, fuel, accel);
    }
    public void updatePart(){
        buyPrice +=10;
    }


}
