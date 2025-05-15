package seng201.team0.gui;
import javafx.scene.Node;
import seng201.team0.models.Route;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.stage.Stage;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.beans.value.ObservableValue;
import javafx.beans.value.ChangeListener;
import javafx.event.ActionEvent;
import seng201.team0.services.DataServiceController;
import seng201.team0.services.SceneSwitcher;


import java.io.IOException;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

/**
 * Route selector controller, acsessed from either the map screen or when finishing a route
 */
public class RouteController implements Initializable {

    @FXML
    private ListView<Route> mapList;

    @FXML
    private Button raceButton;

    @FXML
    private ListView<String> statsList;

    @FXML
    private ImageView mapImage;

    private List<Route> nextRoutes = DataServiceController.User.getCurrentRoute().getNextRoutes();
    private int indexPos=0;

    public void initialize(URL url, ResourceBundle resourceBundle) {
        mapList.getItems().addAll(nextRoutes);
        mapList.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<Route>() {
            @Override
            public void changed(ObservableValue<? extends Route> arg0, Route arg1, Route arg2) {
                indexPos=mapList.getSelectionModel().getSelectedIndex();
                changeMap(indexPos);
            }
        });}




    ;private void changeMap(int indexPos){
        mapImage.setImage(new Image(nextRoutes.get(indexPos).getRouteImagePath()));
        statsList.getItems().clear();
        statsList.getItems().addAll(nextRoutes.get(indexPos).getRouteDescription());
    }
    @FXML
    void racePress(ActionEvent event) throws IOException {
        DataServiceController.User.changeCurrentRoute(nextRoutes.get(indexPos));
        SceneSwitcher.switchToRace((Stage)((Node)event.getSource()).getScene().getWindow());

    }
}
