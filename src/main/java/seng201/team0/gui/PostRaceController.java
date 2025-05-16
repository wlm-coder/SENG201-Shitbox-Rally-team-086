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
import seng201.team0.services.DataServiceController;
import seng201.team0.services.GameOverService;
import seng201.team0.services.SceneSwitcher;
import seng201.team0.services.Username;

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
    Car car = DataServiceController.User.getCurrentCar();
    List<String> carInfo = List.of(car.getCarName(),car.getInstalledEngine(), car.getInstalled_suspension(),car.getInstalledBrakes(),car.getInstalledFueltanks(),car.getInstalledTyres());
    carStats.getItems().addAll(carInfo);

}
void continuePress(ActionEvent event) throws Exception {
    DataServiceController.gameOverService.updateGamerOver("You Finished the Season",score, placing);
    DataServiceController.garageServices.updateShop();
    SceneSwitcher.switchToGarage((Stage)((Node)event.getSource()).getScene().getWindow());
}
}
