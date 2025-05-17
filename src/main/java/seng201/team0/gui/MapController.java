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
        String imagePath = maps.get(indexPos).getImageIconPath();

        System.out.println("Change selected map: "+imagePath);

        mapImage.setImage(new Image(imagePath));
        System.out.println("1");
        statsList.getItems().clear();
        System.out.println("2");
        String entries = "Entries: " + maps.get(indexPos).getNumberOfEntries();
        System.out.println("3");
        String maxPrizeMoney = "Prize Money: " + maps.get(indexPos).getMaxPrizeMoney();
        System.out.println("4");
        String Duration = "Duration: " + maps.get(indexPos).getDuration() + " Hours";
        System.out.println("5");
        statsList.getItems().addAll(List.of(entries, maxPrizeMoney, Duration));
        System.out.println("6");

        System.out.println(statsList);
    }


    @FXML
    void racePress(ActionEvent event) throws IOException {
        System.out.println("Move to the next route.");
        MapRouteDataService.setCurrentMap(maps.get(indexPos));
        System.out.println("MRDS map has been set");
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
