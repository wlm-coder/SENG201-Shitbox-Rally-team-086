package seng201.team0.gui;

import javafx.animation.AnimationTimer;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.AnchorPane;
import seng201.team0.race.RaceCar;
import seng201.team0.race.Road;
import seng201.team0.race.RoadSegment;
import seng201.team0.race.Vector2;

import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;

public class RaceController implements Initializable {
    RaceCar car;
    ArrayList<Vector2> cornerNodes;
    ArrayList<RoadSegment> roadSegments;



    @FXML
    private AnchorPane plane;

    AnimationTimer gameLoop;
    double deltaTime;
    double lastNano;
    double cameraX;
    double cameraY;

    Road trackRoute;

    public void pressed(KeyEvent keyEvent) {
//        switch(keyEvent.getCode()){
//            case KeyCode.W -> cameraY -= 1;
//            case KeyCode.S -> cameraY += 1;
//            case KeyCode.A -> cameraX -= 1;
//            case KeyCode.D -> cameraX += 1;
//        }
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle){
        gameLoop = new AnimationTimer() {
            @Override
            public void handle(long l) {
                update();
            }
        };
        load();
        gameLoop.start();
    }

    private void load() {
        cameraX = 0.0;
        cameraY = 0.0;
        lastNano = System.nanoTime();

        ArrayList<Vector2> points = new ArrayList<Vector2>();
        points.add(new Vector2(0,0));
        points.add(new Vector2(20,0));
        points.add(new Vector2(20,20));
        points.add(new Vector2(20,40));

        this.trackRoute = new Road(
                points,
                this,
                10d
        );
    }

    private void update(){
        long newNano = System.nanoTime();
        deltaTime = 100*(newNano-lastNano)/1e9;
        lastNano = newNano;

    }
}
