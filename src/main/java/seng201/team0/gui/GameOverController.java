package seng201.team0.gui;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import seng201.team0.services.DataServiceController;

import java.net.URL;
import java.util.ResourceBundle;

public class GameOverController implements Initializable {

    @FXML
    private Label userName5;

@Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
    userName5.setText("");


    }
public String getGameOver(){
    String user = DataServiceController.User.getName();
    String races = String.valueOf(DataServiceController.User.getNoOfRaces());
    String money = String.valueOf(DataServiceController.User.getMoney());
    return "Game Over! Your name was " + user + ". You finished " + races + " races and earned " + money + " coins.";

}}
