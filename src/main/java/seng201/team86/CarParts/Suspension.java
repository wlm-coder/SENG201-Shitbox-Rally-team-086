package seng201.team86.CarParts;

import seng201.team86.services.DataServiceController;

import java.util.List;

/**
 * Car part Suspension. has handling modifier for the car
 * @author sam
 */
public class Suspension implements Car_parts{
    private final String name;
    private final String flavourtext;
    private Car linkedCar = DataServiceController.Stock_Car;
    private String image;

    private int buyPrice;
    private final int sellPrice;
    private boolean is_bought;
    private final int weight;

    private final double handlingMod;

    public Suspension(String tyre_name, String flavourtext, int buyPrice, int sellPrice, int weight, double handlingMod, String image) {
        name = tyre_name;
        this.flavourtext = flavourtext;
        this.buyPrice = buyPrice;
        this.sellPrice = sellPrice;
        this.is_bought = false;
        this.weight = weight;
        this.handlingMod = handlingMod;
        this.image = image;
    }

    public String getName(){return name;}
    public String getFlavourText(){return flavourtext;}
    public int getBuyPrice(){return buyPrice;}
    public int getSellPrice(){return sellPrice;}
    public boolean isBought(){return is_bought;}
    public int getWeight(){return weight;}
    public void changeLinkedCar(Car car){
        linkedCar = car;}
    public Car getLinkedCar(){try{return linkedCar;}catch(NullPointerException e){return DataServiceController.Stock_Car;}}
    public String getImage(){return image;}

    public double getHandlingMod(){return handlingMod;}
    public void buy(){is_bought = true;}
    public void sell(){is_bought = false;}
    @Override
    public List<String> getStatString(){
        String bought = "bought: ".concat(String.valueOf(is_bought));
        String car = "Is on: ".concat(String.valueOf(getLinkedCar().getCarName()));
        String weight = "weight: ".concat(String.valueOf(getWeight()));
        String decel = "Handling: ".concat(String.valueOf(getHandlingMod()));
        return List.of(bought, car, weight, decel);
    }
    public void updatePart(){
        buyPrice +=10;
    }
}
