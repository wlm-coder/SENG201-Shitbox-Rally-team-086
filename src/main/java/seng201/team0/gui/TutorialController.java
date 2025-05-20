package seng201.team0.gui;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import seng201.team0.services.SceneSwitcher;

import java.io.IOException;


public class TutorialController {

    @FXML
    private Button Continue;

    @FXML
    void Continue(ActionEvent event) throws IOException {
        SceneSwitcher.switchToGarage();
    }

}

