package seng201.team0.gui;

import seng201.team0.race.RaceCar;
import seng201.team0.race.Road;
import seng201.team0.race.RoadSegment;
import seng201.team0.race.Vector2;
import javafx.animation.AnimationTimer;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.AnchorPane;

import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;

public class RaceController implements Initializable {
    ArrayList<Vector2> cornerNodes;
    ArrayList<RoadSegment> roadSegments;

    @FXML
    private AnchorPane plane;
    @FXML
    private Label race_name_text;
    @FXML
    private Label velocity_text;
    @FXML
    public Label xy_position;

    AnimationTimer gameLoop;
    double deltaTime;
    double lastNano;
    Vector2 screenSize;
    Vector2 screenCenter;

    Road trackRoute;
    RaceCar raceCar;

    boolean w_pressed = false;
    boolean s_pressed = false;
    boolean a_pressed = false;
    boolean d_pressed = false;
    boolean shift_pressed = false;

    public void pressed(KeyEvent keyEvent) {
        System.out.println("Pressed");
        switch (keyEvent.getCode()) {
            case W -> w_pressed = true;
            case S -> s_pressed = true;
            case A -> a_pressed = true;
            case D -> d_pressed = true;
            case SHIFT -> shift_pressed = true;
        }

        System.out.println(keyEvent.getCode().getChar());
        if (keyEvent.getCode() == KeyCode.SEMICOLON ){
            raceCar.getPosition().set(0,0); // Developer code to reset car to starting line
        }
    }

    public void released(KeyEvent keyEvent) {
        System.out.println("Released");
        switch (keyEvent.getCode()) {
            case W -> w_pressed = false;
            case S -> s_pressed = false;
            case A -> a_pressed = false;
            case D -> d_pressed = false;
            case SHIFT -> shift_pressed = false;
        }
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle){
        System.out.println("Initialize RaceController");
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
        System.out.println("Loading RaceController");

        if (plane == null) {
            throw new RuntimeException("AnchorPane plane cannot be null!");
        }

        this.screenSize = new Vector2(800,800);
        this.screenCenter = new Vector2(screenSize.getX()/2,screenSize.getY()/2);

        lastNano = System.nanoTime();
        ArrayList<Vector2> points = new ArrayList<Vector2>();
        points.add(new Vector2(0, 0));
        points.add(new Vector2(1600, 1000));
        points.add(new Vector2(1570, 1186));
        points.add(new Vector2(1486, 1352));
        points.add(new Vector2(1352, 1486));
        points.add(new Vector2(1186, 1570));
        points.add(new Vector2(1000, 1600));
        points.add(new Vector2(814, 1570));
        points.add(new Vector2(648, 1486));
        points.add(new Vector2(514, 1352));
        points.add(new Vector2(430, 1186));
        points.add(new Vector2(400, 1000));
        points.add(new Vector2(430, 814));
        points.add(new Vector2(514, 648));
        points.add(new Vector2(648, 514));
        points.add(new Vector2(814, 430));
        points.add(new Vector2(1000, 400));
        points.add(new Vector2(1186, 430));
        points.add(new Vector2(1352, 514));
        points.add(new Vector2(1486, 648));
        points.add(new Vector2(1570, 814));

        this.trackRoute = new Road(
                points,
                plane,
                80d
        );


        this.raceCar = new RaceCar(10,1000,new Vector2(0,0),0,1, plane);


        System.out.println("End of RaceController Loading");
    }

    private void updateScreenText(){
        this.velocity_text.setText("Velocity: " + Math.round(raceCar.getSpeed())+ " km/h");
        this.xy_position.setText("XY: " + Math.round(raceCar.getX()) + " " + Math.round(raceCar.getY()));
    }

    private void update(){
        long newNano = System.nanoTime();
        deltaTime = 100*(newNano-lastNano)/1e9;
        lastNano = newNano;

        if (w_pressed){
            this.raceCar.accelerateForwards(.040);
        }
        if (s_pressed){
            this.raceCar.accelerateForwards(-.025);
        }
        if (a_pressed) {
            this.raceCar.addFrontAngle(-.01); // In radians
        }
        if (d_pressed) {
            this.raceCar.addFrontAngle(+.01); // In radians
        }

        this.raceCar.update(deltaTime);

        // Update screen information
        updateScreenText();
        this.raceCar.updateSpriteRotation();
        trackRoute.updateRoadSegements(Vector2.sub(raceCar.getPosition(), screenCenter));
    }
}
