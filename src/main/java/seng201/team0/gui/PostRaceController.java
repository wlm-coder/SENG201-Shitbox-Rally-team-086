package seng201.team0.gui;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.Button;
import javafx.stage.Stage;
import seng201.team0.models.Car;
import seng201.team0.services.*;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

public class PostRaceController implements Initializable {

    @FXML
    private ListView<String> LeaderBoard;

    @FXML
    private Label Placement;

    @FXML
    private Label Reason;

    @FXML
    private Button contiue;

    @FXML
    private ListView<String> carStats;

    private int placing;
    private String reason;
    private double score;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
Reason.setText(String.valueOf(DataServiceController.User.getTime()));
Placement.setText(String.valueOf(MapRouteDataService.getCurrentlySelectedMap()));
Car car = DataServiceController.User.getCurrentCar();
        List<String> carInfo = List.of(car.getCarName(), car.getInstalledEngine(), car.getInstalled_suspension(), car.getInstalledBrakes(), car.getInstalledFueltanks(), car.getInstalledTyres());
        carStats.getItems().addAll(carInfo);
        LeaderBoard.getItems().clear();

    }
    @FXML
    void continuePress(ActionEvent event) throws Exception {

        if (DataServiceController.User.getCurrentRaceNumber()<DataServiceController.User.getNoOfRaces()) {
            DataServiceController.gameOverService.updateGamerOver(score, placing);
            DataServiceController.garageServices.updateShop();
            DataServiceController.User.updateRaceNumber();
        SceneSwitcher.switchToGarage();
        }
        else{
            DataServiceController.gameOverService.updateGamerOver(score, placing);
            DataServiceController.gameOverService.updateReasonForGameOver("You have Finished All Races");
            SceneSwitcher.switchToGameOver();
        }

    }
}
