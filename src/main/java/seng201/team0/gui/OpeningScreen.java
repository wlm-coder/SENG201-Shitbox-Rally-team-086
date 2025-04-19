package seng201.team0.gui;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.MenuButton;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;

public class OpeningScreen {
    private int difficutly=0;
    @FXML
    private MenuButton Difficulty_chooser;

    @FXML
    private Button Start_button;

    @FXML
    private TextField Username_input;

    @FXML
    void Select_easy(ActionEvent event) {
        Difficulty_chooser.setText("Easy");
        difficutly = 1;
    }

    @FXML
    void Select_hard(ActionEvent event) {
        Difficulty_chooser.setText("Hard");
        difficutly = 3;

    }

    @FXML
    public void Select_med(ActionEvent event) {
        Difficulty_chooser.setText("Medium");
        difficutly = 2;

    }

    @FXML
    void User_init(MouseEvent event) {
        if ((Username_input.getText().length()<5) || (Username_input.getText().length()>15)) {
            Start_button.setText("Please enter a Username Between 5 and 15 characters");
        }
        else if (Difficulty_chooser.getText().equals("Difficulty")) {
            Start_button.setText("Please enter a Difficulty");
        }
        else {


            MainWindow.Init_Go(Username_input.getText(),difficutly);
        }
    }

}
