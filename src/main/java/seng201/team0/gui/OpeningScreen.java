package seng201.team0.gui;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.control.*;

import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;
import seng201.team0.services.DataServiceController;
import seng201.team0.services.SceneSwitcher;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

/**
 * the Opening Screen. thats it. picks your name, difficuly and number of races.
 *
 *
 */

public class OpeningScreen implements Initializable {
    private int difficutly_int=0;
    private String[] difficulty = {"Easy","Medium","Hard", "Dev"};


    @FXML
    private Button Start_button;


    @FXML
    private Slider raceNumber;
    @FXML
    private TextField Username_input;

    @FXML
    private Label popup;


    @FXML
    private ChoiceBox<String> ChoiceBox;

    public void init(Stage stage) {

    }


    @FXML
    void User_init(MouseEvent event) throws IOException {
        if ((Username_input.getText().length()<5) || (Username_input.getText().length()>15)) {
            popup.setText("Please enter a Username Between 5 and 15 characters");
        }
        else if (ChoiceBox.getValue().equals("Difficulty")) {
            popup.setText("Please enter a Difficulty");
        }
        else {
            DataServiceController.Init_Go(Username_input.getText(),difficutly_int, (int) raceNumber.getValue());
            SceneSwitcher.switchToGarage();
            popup.setText("Works!!!");
        }
    }
    private void Dif_button(ActionEvent event) {
        if (ChoiceBox.getValue().equals("Easy")) {difficutly_int=1;}
        else if (ChoiceBox.getValue().equals("Medium")) {difficutly_int=2;}
        else if (ChoiceBox.getValue().equals("Hard")) {difficutly_int=3;}
        else if (ChoiceBox.getValue().equals("Dev")) {difficutly_int=4;}

        }
    }
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        popup.setText("");
        ChoiceBox.setValue("Difficulty");
        ChoiceBox.getItems().addAll(difficulty);
        ChoiceBox.setOnAction((this::Dif_button));
    }
}
