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
import seng201.team0.services.Map;
import seng201.team0.services.MapRouteDataService;
import seng201.team0.services.SceneSwitcher;


import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.ResourceBundle;
import java.util.stream.Collector;
import java.util.stream.Collectors;

/**
 * controls the map selector screen. acsessed from the garage and allows you to go into the route screen
 *
 * @author sam
 */

public class MapController implements Initializable {

    @FXML
    private ListView<String> mapList;

    @FXML
    private Button raceButton;

    @FXML
    private ListView<String> statsList;

    @FXML
    private ImageView mapImage;

    private int indexPos = 0;
    private List<Map> maps = getMaps();


    public void initialize(URL url, ResourceBundle resourceBundle) {
        mapList.getItems().addAll(maps.stream().map(Map::getName).toList());
        mapList.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<String>() {
            @Override
            public void changed(ObservableValue<? extends String> arg0, String arg1, String arg2) {
                indexPos = mapList.getSelectionModel().getSelectedIndex();
                changeMap(indexPos);
            }
        });
    }

    private void changeMap(int indexPos) {
        mapImage.setImage(new Image(maps.get(indexPos).getImageIconPath()));
        statsList.getItems().clear();
        String entries = "Entries: " + maps.get(indexPos).getNumberOfEntries();
        String maxPrizeMoney = "Prize Money: " + maps.get(indexPos).getMaxPrizeMoney();
        String Duration = "Duration: " + maps.get(indexPos).getDuration() + " Hours";
        statsList.getItems().addAll(List.of(entries, maxPrizeMoney, Duration));
    }


    @FXML
    void racePress(ActionEvent event) throws IOException {

        MapRouteDataService.setCurrentMap(maps.get(indexPos));
        SceneSwitcher.switchToRoute();

    }

    private List<Map> getMaps() {
        Random rand = new Random();
        Map ita;
        Map jp;
        Map nz;
        if (rand.nextBoolean()) {
            ita = Map.ItalyForward;
        } else {
            ita = Map.ItalyReversed;
        }
        if (rand.nextBoolean()) {
            jp = Map.JapanForward;
        } else {
            jp = Map.JapanReversed;
        }
        if (rand.nextBoolean()) {
            nz = Map.NZForward;
        } else {
            nz = Map.NZReversed;
        }
        return List.of(ita, jp, nz);
    }
}
