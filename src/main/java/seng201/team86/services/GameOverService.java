package seng201.team86.services;

import java.util.ArrayList;

/**
 * just stores all the info for the game over screen
 * the reason its set to parts is bc you can softlock yourself at the start
 */
public class GameOverService {
    private String reasonForGameOver = "You bought and sold too many parts without a car";
    private ArrayList<Double> averagePlacing;
    private int totalMoney;
    private int noOfCompleted = 0;

    public GameOverService() {
        averagePlacing = new ArrayList<Double>();
    }

    /**
     * updates the information for the game over screen. it takes  in the placing and the money from the place and adds it to two lists
     * @param placing
     * @param money
     */
    public void updateGamerOver(double placing, int money){
        averagePlacing.add(placing);
        totalMoney+=money;
        noOfCompleted++;

    }
    public void updateReasonForGameOver(String reason){
        this.reasonForGameOver = reason;
    }
    public String getReasonForGameOver() {return reasonForGameOver;}
    public double getAveragePlacing(){
        if (noOfCompleted == 0){return 0;}
        else{
        double sum = 0;
        for (double placing : averagePlacing){
            sum+=placing;
        }
        sum=sum/averagePlacing.size();
        return sum;
        }}
    public int getTotalMoney(){return totalMoney;}
    public int getNoOfCompleted(){return noOfCompleted;}
}
