package seng201.team86.Controllers;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import seng201.team86.services.SceneSwitcher;

import java.io.IOException;

/**
 * the tutorial Screen. it just has a button to go to the garage.
 */
public class TutorialController {

    @FXML
    private Button Continue;

    @FXML
    void Continue(ActionEvent event) throws IOException {
        SceneSwitcher.switchToGarage();
    }

}

