package seng201.team0.gui;

import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;
import javafx.scene.shape.Rectangle;
import seng201.team0.race.*;
import javafx.animation.AnimationTimer;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.AnchorPane;

import java.net.URL;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.ResourceBundle;

public class RaceController implements Initializable {
    ArrayList<GasStation> gasStations;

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
    @FXML
    public Label finished_label;

    AnimationTimer gameLoop;
    double deltaTime;
    double lastNano;
    private static final int FPS_SAMPLES = 100;
    private final ArrayDeque<Double> frameTimes = new ArrayDeque<>(FPS_SAMPLES);
    Vector2 screenSize;
    Vector2 screenCenter;

    Road trackRoute;
    RaceCar raceCar;

    double stopwatchTimer = 0;

    // Booleans for when a key is being pressed
    boolean w_pressed = false;
    boolean s_pressed = false;
    boolean a_pressed = false;
    boolean d_pressed = false;
    boolean q_pressed = false;
    boolean e_pressed = false;
    boolean shift_pressed = false;
    boolean y_pressed = false;
    boolean n_pressed = false;

    boolean in_menu = false;
    boolean finished = false;
    double finishTime = 0d;

    public void pressed(KeyEvent keyEvent) {
        switch (keyEvent.getCode()) {
            case W -> w_pressed = true;
            case S -> s_pressed = true;
            case A -> a_pressed = true;
            case D -> d_pressed = true;
            case Q -> q_pressed = true;
            case E -> e_pressed = true;
            case SHIFT -> shift_pressed = true;
            case Y -> y_pressed = true;
            case N -> n_pressed = true;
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
            case Q -> q_pressed = false;
            case E -> e_pressed = false;
            case SHIFT -> shift_pressed = false;
            case Y -> y_pressed = false;
            case N -> n_pressed = false;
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


        // Add the gas stations
        this.gasStations = new ArrayList<GasStation>();
        this.gasStations.add(new GasStation(new Vector2(380, 800), 100, plane));
        this.gasStations.add(new GasStation(new Vector2(1570, 814), 100, plane));

        ArrayList<Vector2> points = new ArrayList<>();
        ArrayList<Material> materials = new ArrayList<>();

// — Start / Finish straight (asphalt)
        points.add( new Vector2( 0, 0 ) );   materials.add(Material.ASPHALT);
        points.add( new Vector2( 1000, 0 ) );   materials.add(Material.ASPHALT);
        points.add( new Vector2( 2000, 1000 ) );   materials.add(Material.ASPHALT);
        points.add( new Vector2( 2500, 1400 ) );   materials.add(Material.ASPHALT);
        points.add( new Vector2( 2500, 1400 ) );   materials.add(Material.DIRT);
        points.add( new Vector2( 3500, 2400 ) );   materials.add(Material.DIRT);
        points.add( new Vector2( 3600, 2400 ) );   materials.add(Material.DIRT);
        points.add( new Vector2( 3600, 2800 ) );   materials.add(Material.DIRT);
        points.add( new Vector2( 3700, 2900 ) );   materials.add(Material.ASPHALT);
        points.add( new Vector2( 3900, 3600 ) );   materials.add(Material.ASPHALT);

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
        this.velocity_text.setText(Math.round(raceCar.getSpeed() * 10) + " km/h");
        this.xy_position.setText("XY: " + Math.round(raceCar.getX()) + " " + Math.round(raceCar.getY()));

        //Stopwatch timer
        int milliPlace = (int) Math.floor((stopwatchTimer * 100) % 100);
        int secondsPlace = (int) Math.floor(stopwatchTimer % 60);
        int minutesPlace = (int) Math.floor(stopwatchTimer / 60);
        this.stopwatch_label.setText(minutesPlace + ":" + secondsPlace + ":" + milliPlace);

        // Manage the fuel label
        double fuel = raceCar.getCurrentFuel();
        double maxFuel = raceCar.getMAX_FUEL();
        this.fuel_label.setText(Math.round(fuel) + "/" + Math.round(maxFuel) + " L");
        if (fuel > maxFuel * .5) {
            fuel_label.setTextFill(Color.rgb(87, 87, 87));
        } else if (fuel > maxFuel * .15) {
            fuel_label.setTextFill(Color.DARKGOLDENROD);
        } else {
            fuel_label.setTextFill(Color.DARKRED);
        }

        // Update fps label
        double avgDelta = frameTimes.stream()
                .mapToDouble(Double::doubleValue)
                .average()
                .orElse(deltaTime);  // fallback

        double avgFps = 1.0 / avgDelta;
        this.fps_label.setText(String.format("FPS: %.1f", avgFps));


        // Finished screen
//        finished_label.setOpacity(0);
        if (finished) {
            finished_label.setOpacity(1);
        } else {
            finished_label.setOpacity(0);
        }
    }

    private void update() {
        long newNano = System.nanoTime();
        deltaTime = (newNano - lastNano) / 1e9; // Time is seconds
        lastNano = newNano;
        frameTimes.addLast(deltaTime);
        if (frameTimes.size() > FPS_SAMPLES) {
            frameTimes.removeFirst();
        }

        if (!in_menu) {
            // Increase the stopwatch
            if (raceCar.isCarOnTrack()){
                stopwatchTimer += deltaTime;
            } else {
                stopwatchTimer += 2*deltaTime; // Double time if the player is off the track
            }

            handleUserInput();
            this.raceCar.update(deltaTime);

            // Check if player has ran out of fuel
            if (!this.raceCar.doesHaveFuel()) {
                System.out.println("Ran out of fuel");
            }

            // Check if player has reached the end of the race
            if (Vector2.distance(raceCar.getPosition(), this.trackRoute.getFinishPosition()) < this.trackRoute.getRoadRadius()) {
                if (!finished){
                    finished = true;
                    finishTime = lastNano/1e9;
                    System.out.println("Player has finished the race with time: "+finishTime+" seconds");
                    this.raceCar.brake(5);
                }
            }
        }

        // Update screen information
        updateScreenText();
        trackRoute.updateRoadSegements(Vector2.sub(raceCar.getPosition(), screenCenter));
        for (GasStation station: this.gasStations){
            station.updateSpriteScreenLocation(Vector2.sub(raceCar.getPosition(), screenCenter));
        }

    }

    public void handleUserInput() {
        if (w_pressed) {
            this.raceCar.accelerateForwards(2.0);
        }
        if (s_pressed) {
            this.raceCar.accelerateForwards(-1.25);
        }
        if (a_pressed) {
            this.raceCar.addTurnAngle(-.014);
        }
        if (d_pressed) {
            this.raceCar.addTurnAngle(+.014);
        }
        if (q_pressed) {
            this.raceCar.addTurnAngle(-.024);
        }
        if (e_pressed) {
            this.raceCar.addTurnAngle(+.024);
        }
        if (shift_pressed) {
            this.raceCar.brake(.03);
        }
    }
}
