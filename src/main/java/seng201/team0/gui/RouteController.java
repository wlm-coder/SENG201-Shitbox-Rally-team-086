package seng201.team0.gui;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.beans.value.ObservableValue;
import javafx.beans.value.ChangeListener;
import javafx.event.ActionEvent;
import seng201.team0.services.DataServiceController;
import seng201.team0.services.MapRouteDataService;
import seng201.team0.services.Route;
import seng201.team0.services.SceneSwitcher;


import java.io.IOException;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;
import java.util.stream.Collectors;

/**
 * Route selector controller, acsessed from either the map screen or when finishing a route
 */
public class RouteController implements Initializable {

    @FXML
    private ListView<String> routeList;

    @FXML
    private Button raceButton;

    @FXML
    private ListView<String> statsList;

    @FXML
    private ImageView mapImage;

    private int indexPos = 0;


    public void initialize(URL url, ResourceBundle resourceBundle) {
        routeList.getItems().addAll(MapRouteDataService.getRouteOptions().stream().map(Route::getName).toList());
        changeMap(0);
        routeList.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<String>() {
            @Override
            public void changed(ObservableValue<? extends String> arg0, String arg1, String arg2) {
                indexPos = routeList.getSelectionModel().getSelectedIndex();
                changeMap(indexPos);
            }
        });
    }

    private void changeMap(int indexPos) {
        Route selectedRoute = MapRouteDataService.getRouteOptions().get(indexPos);
        mapImage.setImage(new Image(selectedRoute.getImagePath()));
        statsList.getItems().clear();
        statsList.getItems().addAll(selectedRoute.getStats());
    }

    @FXML
    void racePress(ActionEvent event) throws IOException {
        Route selectedRoute = MapRouteDataService.getRouteOptions().get(indexPos);
        MapRouteDataService.selectRoute(selectedRoute);
        SceneSwitcher.switchToRace();
    }
}
