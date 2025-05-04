package seng201.team0.gui;

import javafx.fxml.FXML;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.AnchorPane;
import seng201.team0.race.RaceCar;
import seng201.team0.race.RoadSegment;
import seng201.team0.race.Vector2;

import java.util.ArrayList;

public class RaceController {
    RaceCar car;
    ArrayList<Vector2> cornerNodes;
    ArrayList<RoadSegment> roadSegments;



    @FXML
    private AnchorPane plane;



    public void pressed(KeyEvent keyEvent) {
//        switch(keyEvent.getCode()){
//            case KeyCode.W -> cameraY -= 1;
//            case KeyCode.S -> cameraY += 1;
//            case KeyCode.A -> cameraX -= 1;
//            case KeyCode.D -> cameraX += 1;
//        }
    }
}
