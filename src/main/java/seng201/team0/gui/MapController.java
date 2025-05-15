package seng201.team0.gui;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.stage.Stage;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import seng201.team0.models.Map;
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
 * controls the map selector screen. acsessed from the garage
 */

public class MapController implements Initializable {

    @FXML
    private ListView<Map> mapList;

    @FXML
    private Button raceButton;

    @FXML
    private ListView<String> statsList;

    @FXML
    private ImageView mapImage;

//    private List<Map> mapOptions = DataServiceController.mapList();
    private int indexPos=0;

    public void initialize(URL url, ResourceBundle resourceBundle) {
//mapList.getItems().addAll(mapOptions);
        mapList.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<Map>() {
@Override
        public void changed(ObservableValue<? extends Map> arg0, Map arg1, Map arg2) {
            indexPos=mapList.getSelectionModel().getSelectedIndex();
            changeMap(indexPos);
        }
        });}




;private void changeMap(int indexPos){
//mapImage.setImage(new Image(mapOptions.get(indexPos).getMapImagePath()));
statsList.getItems().clear();
//statsList.getItems().addAll(mapOptions.get(indexPos).getStatList());
}
@FXML
        void racePress(ActionEvent event) throws IOException {
//DataServiceController.User.changeCurrentMap(mapOptions.get(indexPos));
//DataServiceController.User.changeCurrentRoute(mapOptions.get(indexPos).getFirstRoute());
SceneSwitcher.switchToRoute((Stage)((Node)event.getSource()).getScene().getWindow());

}
}
