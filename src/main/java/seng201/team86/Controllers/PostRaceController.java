package seng201.team86.Controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.Button;
import seng201.team86.CarParts.Car;
import seng201.team86.RaceSimulation.Leaderboard;
import seng201.team86.services.*;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

/**
 * the leaderboard where it shows you place, money won and your reason for finishing
 */

public class PostRaceController implements Initializable {

    @FXML
    private ListView<String> LeaderBoard;
    @FXML
    private Label PlacementLabel;
    @FXML
    private Label FinishTimeLabel;
    @FXML
    private Label PrizeMoneyLabel;
    @FXML
    private Button ContinueButton;
    @FXML
    private ListView<String> carStats;

    private int placing;
    private double score;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        double userTime = DataServiceController.User.getTime();

        //
        String finishTimeText = "DNF";
        if (userTime < 9999) {
            finishTimeText = String.valueOf(DataServiceController.User.getTime());
        }
        FinishTimeLabel.setText(finishTimeText);

        Car car = DataServiceController.User.getCurrentCar();
        Leaderboard leaderBoardOfMap = MapRouteDataService.getCurrentlySelectedMap().getLeaderboard();
        System.out.println(leaderBoardOfMap);

        leaderBoardOfMap.addUserTime(
                DataServiceController.User.getName(),
                DataServiceController.User.getTime(),
                DataServiceController.User.getRaceFinishReason());

        List<String> carInfo = List.of(car.getCarName(), car.getInstalledEngine(), car.getInstalled_suspension(), car.getInstalledBrakes(), car.getInstalledFueltanks(), car.getInstalledTyres());
        carStats.getItems().addAll(carInfo);
        LeaderBoard.getItems().clear();
        LeaderBoard.getItems().addAll(leaderBoardOfMap.getPlacings());

        // Get the user's name, get their placing as an int, then set the label to the user's placing.
        int usersPlacing = leaderBoardOfMap.calculatePlacing(DataServiceController.User.getName());
        int maxPrizeMoney = MapRouteDataService.getCurrentlySelectedMap().getMaxPrizeMoney();
        int userPrizeMoney = switch (usersPlacing){
            case 1 -> maxPrizeMoney;
            case 2 -> maxPrizeMoney/2;
            case 3 -> maxPrizeMoney/4;
            default -> maxPrizeMoney/8;
        };

        DataServiceController.User.addMoney(userPrizeMoney);
        DataServiceController.gameOverService.updateGamerOver(usersPlacing,userPrizeMoney);

        PlacementLabel.setText("Your Placement: " + usersPlacing);
        PrizeMoneyLabel.setText("Prize money: " + userPrizeMoney);
    }

    @FXML
    void continuePress(ActionEvent event) throws Exception {

        if (DataServiceController.User.getCurrentRaceNumber() < DataServiceController.User.getNoOfRaces()) {
            DataServiceController.gameOverService.updateGamerOver(score, placing);
            DataServiceController.garageServices.updateShop();
            DataServiceController.User.updateRaceNumber();
            SceneSwitcher.switchToGarage();
        } else {
            DataServiceController.gameOverService.updateGamerOver(score, placing);
            DataServiceController.gameOverService.updateReasonForGameOver("You have Finished All Races");
            SceneSwitcher.switchToGameOver();
        }

    }
}
