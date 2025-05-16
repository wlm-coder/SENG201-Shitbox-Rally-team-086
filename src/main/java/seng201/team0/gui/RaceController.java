package seng201.team0.gui;

import javafx.scene.image.ImageView;
import javafx.scene.paint.Color;
import seng201.team0.race.*;
import javafx.animation.AnimationTimer;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.AnchorPane;
import seng201.team0.services.DataParserService;
import seng201.team0.services.SceneSwitcher;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Random;
import java.util.ResourceBundle;

public class RaceController implements Initializable {
    @FXML
    private AnchorPane plane;
    @FXML
    private Label raceNameLabel;
    @FXML
    private Label velocityTextLabel;
    @FXML
    public Label xy_position;
    @FXML
    public Label fuelLabel;
    @FXML
    public Label fpsLabel;
    @FXML
    public Label stopwatch_label;
    @FXML
    public Label finishedLabel;
    @FXML
    public Label gasDistanceLabel;
    @FXML
    public Label finishSubtextLabel;
    @FXML
    public ImageView racecarImage;

    Random random = new Random(); // Randomizer for random events.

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
    double distanceToClosestGasStation = 0;

    // Booleans for when a key is being pressed
    boolean w_pressed = false;
    boolean s_pressed = false;
    boolean a_pressed = false;
    boolean d_pressed = false;
    boolean q_pressed = false;
    boolean e_pressed = false;
    boolean y_pressed = false;
    boolean n_pressed = false;
    boolean shift_pressed = false;
    boolean space_pressed = false;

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
            case Y -> y_pressed = true;
            case N -> n_pressed = true;
            case SHIFT -> shift_pressed = true;
            case SPACE -> space_pressed = true;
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
            case Y -> y_pressed = false;
            case N -> n_pressed = false;
            case SHIFT -> shift_pressed = false;
            case SPACE -> space_pressed = false;
        }
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        System.out.println("Initialize RaceController");
        gameLoop = new AnimationTimer() {
            @Override
            public void handle(long l) {
                try {
                    update();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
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

        // Add the gas stations and track
        this.trackRoute = DataParserService.loadRoad("test", plane);
        Leaderboard leaderboard = DataParserService.loadLeaderboard("test");

        // Create the race car
        this.raceCar = new RaceCar(new Vector2(0, 0), 0, plane, racecarImage, this.trackRoute);

        System.out.println("End of RaceController Loading");
    }

    private void updateScreenText() {
        this.velocityTextLabel.setText(Math.round(raceCar.getSpeed() / 10) + " km/h");
        this.xy_position.setText("XY: " + Math.round(raceCar.getX()) + " " + Math.round(raceCar.getY()));

        //Stopwatch timer
        int milliPlace = (int) Math.floor((stopwatchTimer * 100) % 100);
        int secondsPlace = (int) Math.floor(stopwatchTimer % 60);
        int minutesPlace = (int) Math.floor(stopwatchTimer / 60);
        this.stopwatch_label.setText(minutesPlace + ":" + secondsPlace + ":" + milliPlace);

        // Manage the fuel label
        double fuel = raceCar.getCurrentFuel();
        double maxFuel = raceCar.getMAX_FUEL();
        this.fuelLabel.setText(Math.round(fuel) + "/" + Math.round(maxFuel) + " L");
        if (fuel > maxFuel * .5) {
            fuelLabel.setTextFill(Color.rgb(87, 87, 87));
        } else if (fuel > maxFuel * .15) {
            fuelLabel.setTextFill(Color.DARKGOLDENROD);
        } else {
            fuelLabel.setTextFill(Color.DARKRED);
        }
        // Manage fuel distance label
        gasDistanceLabel.setText(String.format("Closest Gas: %.1f km", distanceToClosestGasStation / 1000));

        // Update fps label
        double avgDelta = frameTimes.stream()
                .mapToDouble(Double::doubleValue)
                .average()
                .orElse(deltaTime);  // fallback

        double avgFps = 1.0 / avgDelta;
        this.fpsLabel.setText(String.format("FPS: %.1f", avgFps));

        // Finished screen
//        finished_label.setOpacity(0);
        if (finished) {
            finishedLabel.setOpacity(1);
            finishSubtextLabel.setOpacity(1);
        } else {
            finishedLabel.setOpacity(0);
            finishSubtextLabel.setOpacity(0);
        }
    }

    private void update() throws IOException {
        long newNano = System.nanoTime();
        deltaTime = (newNano - lastNano) / 1e9; // Time is seconds
        lastNano = newNano;
        frameTimes.addLast(deltaTime);
        if (frameTimes.size() > FPS_SAMPLES) {
            frameTimes.removeFirst();
        }

        handleUserInput();

        if (!in_menu && !finished) {
            handleRandomEvents(); // Might trigger a menu

            // Check if the player is at a petrol station
            boolean atopGasStation = false;
            distanceToClosestGasStation = 99999;
            for (GasStation gasStation : trackRoute.getGasStations()) {
                if (gasStation.isPositionOnGasStation(raceCar.getPosition())) {
                    atopGasStation = true;
                }
                double distanceToGas = Vector2.distance(gasStation.getPosition(), raceCar.getPosition());
                if (distanceToGas < distanceToClosestGasStation) {
                    distanceToClosestGasStation = distanceToGas;
                }
            }
            if (atopGasStation && raceCar.isStationary()) {
                raceCar.pumpFuel(20 * Math.abs(Math.cos(stopwatchTimer)) * deltaTime);
            }

            // Increase the stopwatch
            stopwatchTimer += deltaTime;
            if (!raceCar.isCarOnTrack() && !atopGasStation) {
                stopwatchTimer += deltaTime; // Time goes twice as fast when off-roading
                stopwatch_label.setTextFill(Color.DARKRED);
            } else {
                stopwatch_label.setTextFill(Color.DARKGRAY);
            }

            this.raceCar.update(deltaTime);

            // Check if player has ran out of fuel
            if (!this.raceCar.doesHaveFuel()) {
                earlyTerminateRace("Player has ran out of fuel");
            }

            // Check if player has reached the end of the race
            if (Vector2.distance(raceCar.getPosition(), this.trackRoute.getFinishPosition()) < this.trackRoute.getRoadRadius()) {
                if (!finished) {
                    finished = true;
                    finishTime = lastNano / 1e9;
                    System.out.println("Player has finished the race with time: " + finishTime + " seconds");
                    this.raceCar.brake(5);
                }
            }


        }

        // Update screen information
        updateScreenText();
        updateMapSpriteLocations();

    }

    private void updateMapSpriteLocations() {
        trackRoute.updateRoadSegements(Vector2.sub(raceCar.getPosition(), screenCenter));
        for (GasStation station : this.trackRoute.getGasStations()) {
            station.updateSpriteScreenLocation(Vector2.sub(raceCar.getPosition(), screenCenter));
        }
    }

    public void handleUserInput() throws IOException {
        if (w_pressed) {
            this.raceCar.accelerateForwards(1500*2.0*deltaTime);
        }
        if (s_pressed) {
            this.raceCar.accelerateForwards(220*-1.25*deltaTime);
        }
        if (a_pressed) {
            this.raceCar.addTurnAngle(220*-.014*deltaTime);
        }
        if (d_pressed) {
            this.raceCar.addTurnAngle(220*+.014*deltaTime);
        }
        if (q_pressed) {
            this.raceCar.addTurnAngle(220*-.024*deltaTime);
        }
        if (e_pressed) {
            this.raceCar.addTurnAngle(220*+.024*deltaTime);
        }
        if (shift_pressed) {
            this.raceCar.brake(220*.023*deltaTime);
        }
        if (space_pressed && finished) {
            // Switch scene
            System.out.println("Attempting to switch to post race scene");
            SceneSwitcher.switchToPostRace();
        }
    }

    public void handleRandomEvents() {
        // Only do random events after 10 seconds, because that would be hella annoying before that.
        if (this.stopwatchTimer > 3 && !in_menu) {
            if (random.nextInt(10000) < 10) {
                System.out.println("RANDOM EVENT");

//                in_menu = true;

                switch (random.nextInt(0, 3)) {
                    case 1: // Passenger
                        System.out.println("Passenger event");
                        break;
                    case 2: // Car breaks down
                        System.out.println("Car broken down");
                        earlyTerminateRace("Car has broken down!");
                        break;
                }

            }
        }
    }

    /** Ends the route and sets the player to DidNotFinish
     * @param reason The reason the player finished early I.E "Ran out of gas"
     */
    private void earlyTerminateRace(String reason) {
        finished = true;
        System.out.println("Player finished race early: "+reason);
    }
}
