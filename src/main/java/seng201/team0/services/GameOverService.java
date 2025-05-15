package seng201.team0.services;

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
    public void updateGamerOver(String reason, double placing, int money){
        reasonForGameOver = reason;
        averagePlacing.add(placing);
        totalMoney+=money;
        noOfCompleted++;

    }
    public String getReasonForGameOver() {return reasonForGameOver;}
    public double getAveragePlacing(){
        double sum = 0;
        for (double placing : averagePlacing){
            sum+=placing;
        }
        sum=sum/averagePlacing.size();
        return sum;
        }
    public int getTotalMoney(){return totalMoney;}
}
