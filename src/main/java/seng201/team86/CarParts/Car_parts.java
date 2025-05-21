package seng201.team86.CarParts;

import java.util.List;

/**
 * for any part thats installed on a car, it has to have all listed class things
 * the reason Car is not under Car parts is because a car is not linked to another car
 * small difference, but pretty important as the parts are doubly linked to the car
 * for shop interations.
 */
public interface Car_parts {
    public String getName();
    String getImage();
    String getFlavourText();
    int getBuyPrice();
    int getSellPrice();
    int getWeight();
    boolean isBought();
    void buy();
    void sell();
    /**
     * Changes the car the part is linked to. used in conjunction with the cars linked parts
     * @param car
     * @author sam
     */
    void changeLinkedCar(Car car);
    Car getLinkedCar();

    /**
     * Returns a list of strings for putting all the different stats into a listview
     * @return String list
     * @author sam
     */
    public List<String> getStatString();

    /**
     * Increases the cost of the part to satisfy the shop updating spec
     * @author sam
     */
    void updatePart();



}

