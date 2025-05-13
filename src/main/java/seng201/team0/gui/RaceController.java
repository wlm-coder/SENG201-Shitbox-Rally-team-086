package seng201.team0.gui;

import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;
import seng201.team0.race.*;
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
    private Label race_name_label;
    @FXML
    private Label velocity_text;
    @FXML
    public Label xy_position;
    @FXML
    public Label fuel_label;
    @FXML
    public Label fps_label;
    @FXML
    public Label stopwatch_label;

    AnimationTimer gameLoop;
    double deltaTime;
    double lastNano;
    Vector2 screenSize;
    Vector2 screenCenter;

    Road trackRoute;
    RaceCar raceCar;

    double stopwatchTimer = 0;

    boolean w_pressed = false;
    boolean s_pressed = false;
    boolean a_pressed = false;
    boolean d_pressed = false;
    boolean shift_pressed = false;

    public void pressed(KeyEvent keyEvent) {
        switch (keyEvent.getCode()) {
            case W -> w_pressed = true;
            case S -> s_pressed = true;
            case A -> a_pressed = true;
            case D -> d_pressed = true;
            case SHIFT -> shift_pressed = true;
        }

        if (keyEvent.getCode() == KeyCode.SEMICOLON) {
            raceCar.getPosition().set(0, 0); // Developer code to reset car to starting line
        }
    }

    public void released(KeyEvent keyEvent) {
        switch (keyEvent.getCode()) {
            case W -> w_pressed = false;
            case S -> s_pressed = false;
            case A -> a_pressed = false;
            case D -> d_pressed = false;
            case SHIFT -> shift_pressed = false;
        }
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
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
        System.out.println("Start of RaceController loading");

        if (plane == null) {
            throw new RuntimeException("AnchorPane plane cannot be null!");
        }

        this.screenSize = new Vector2(1920, 1080);
        this.screenCenter = new Vector2(screenSize.getX() / 2, screenSize.getY() / 2);

        lastNano = System.nanoTime();
        ArrayList<Vector2> points = new ArrayList<Vector2>();
        ArrayList<Material> materials = new ArrayList<Material>();
        points.add(new Vector2(0, 0));
        materials.add(Material.ASPHALT);
        points.add(new Vector2(1600, 1000));
        materials.add(Material.ASPHALT);
        points.add(new Vector2(1570, 1186));
        materials.add(Material.ASPHALT);
        points.add(new Vector2(1486, 1352));
        materials.add(Material.ASPHALT);
        points.add(new Vector2(1352, 1486));
        materials.add(Material.ASPHALT);
        points.add(new Vector2(1186, 1570));
        materials.add(Material.ASPHALT);
        points.add(new Vector2(1000, 1600));
        materials.add(Material.ASPHALT);
        points.add(new Vector2(814, 1570));
        materials.add(Material.DIRT);
        points.add(new Vector2(648, 1486));
        materials.add(Material.DIRT);
        points.add(new Vector2(514, 1352));
        materials.add(Material.ASPHALT);
        points.add(new Vector2(430, 1186));
        materials.add(Material.ASPHALT);
        points.add(new Vector2(400, 1000));
        materials.add(Material.GRAVEL);
        points.add(new Vector2(430, 814));
        materials.add(Material.GRAVEL);
        points.add(new Vector2(514, 648));
        materials.add(Material.GRAVEL);
        points.add(new Vector2(648, 514));
        materials.add(Material.ASPHALT);
        points.add(new Vector2(814, 430));
        materials.add(Material.ASPHALT);
        points.add(new Vector2(1000, 400));
        materials.add(Material.ASPHALT);
        points.add(new Vector2(1186, 430));
        materials.add(Material.GRAVEL);
        points.add(new Vector2(1352, 514));
        materials.add(Material.ASPHALT);
        points.add(new Vector2(1486, 648));
        materials.add(Material.ASPHALT);
        points.add(new Vector2(1570, 814));
        materials.add(Material.ASPHALT);

        this.trackRoute = new Road(
                points,
                plane,
                materials,
                120d
        );


        this.raceCar = new RaceCar(10, 1000, new Vector2(0, 0), 0, 1, plane, this.trackRoute);


        System.out.println("End of RaceController Loading");
    }

    private void updateScreenText() {
        this.velocity_text.setText("Velocity: " + Math.round(raceCar.getSpeed() * 10) + " km/h");
        this.xy_position.setText("XY: " + Math.round(raceCar.getX()) + " " + Math.round(raceCar.getY()));

        //Stopwatch timer
        int milliPlace = (int) Math.floor((stopwatchTimer*100)%100);
        int secondsPlace = (int) Math.floor(stopwatchTimer%60);
        int minutesPlace = (int) Math.floor(stopwatchTimer/60);
        this.stopwatch_label.setText(minutesPlace+":"+secondsPlace+":"+milliPlace);

        // Manage the fuel label
        double fuel = raceCar.getCurrentFuel(); double maxFuel = raceCar.getMAX_FUEL();
        this.fuel_label.setText("Fuel: "+fuel+"/"+maxFuel);
        if (fuel > maxFuel*.5){
            fuel_label.setTextFill(Color.rgb(87,87,87));
        } else if (fuel > maxFuel*.15) {
            fuel_label.setTextFill(Color.LIGHTGOLDENRODYELLOW);
        } else {
            fuel_label.setTextFill(Color.DARKRED);
        }

        // Update fps label
        this.fps_label.setText(
                "FPS: " + Math.round(10 / deltaTime) / 10
        );
    }

    private void update() {
        long newNano = System.nanoTime();
        deltaTime = (newNano - lastNano) / 1e9; // Time is seconds
        lastNano = newNano;

        // Increase the stopwatch
        stopwatchTimer += deltaTime;

        if (w_pressed) {
            this.raceCar.accelerateForwards(2.0);
        }
        if (s_pressed) {
            this.raceCar.accelerateForwards(-1.25);
        }
        if (a_pressed) {
            this.raceCar.addFrontAngle(-.008); // In radians
        }
        if (d_pressed) {
            this.raceCar.addFrontAngle(+.008); // In radians
        }

        this.raceCar.update(deltaTime);

        // Update screen information
        updateScreenText();
        trackRoute.updateRoadSegements(Vector2.sub(raceCar.getPosition(), screenCenter));

        // Check if player has ran out of fuel
        if (!this.raceCar.doesHaveFuel()) {
            System.out.println("Ran out of fuel");
        }

        // Check if player has reached the end of the race
        if (Vector2.distance(raceCar.getPosition(), this.trackRoute.getFinishPosition()) < this.trackRoute.getRoadRadius()) {
            System.out.println("Player has finished the race");
        }
    }
}
