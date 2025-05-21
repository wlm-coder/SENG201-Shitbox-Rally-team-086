package seng201.team0.gui;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import seng201.team0.services.DataServiceController;
import seng201.team0.services.MapRouteDataService;

import java.net.URL;
import java.util.ResourceBundle;

/**
 * the final screen the player should ever see
 * will show the average placement, the total money won and their username
 */
public class GameOverController implements Initializable {
    @FXML
    private Label avPlacing;

    @FXML
    private Label noOFCompleted;

    @FXML
    private Label reason;

    @FXML
    private Label seasonLen;

    @FXML
    private Label totalPriceMoney;

    @FXML
    private Label username;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        username.setText("Name: " + DataServiceController.User.getName());
        avPlacing.setText(String.valueOf("Average placing: " + DataServiceController.gameOverService.getAveragePlacing()));
        seasonLen.setText(String.valueOf("Season length: " + DataServiceController.User.getNoOfRaces()));
        reason.setText(DataServiceController.gameOverService.getReasonForGameOver());

        if (DataServiceController.gameOverService.getNoOfCompleted() == 0) {
            noOFCompleted.setText("Number of Completed races: 0");
        } else {
            noOFCompleted.setText("Number of completed races: " + String.valueOf(DataServiceController.gameOverService.getNoOfCompleted()));
        }
        totalPriceMoney.setText("Total Money: " + String.valueOf(DataServiceController.gameOverService.getTotalMoney()));


    }


}
