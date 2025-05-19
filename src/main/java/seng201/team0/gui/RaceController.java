package seng201.team0.gui;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.Color;
import seng201.team0.race.*;
import javafx.animation.AnimationTimer;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.AnchorPane;
import seng201.team0.services.DataParserService;
import seng201.team0.services.DataServiceController;
import seng201.team0.services.MapRouteDataService;
import seng201.team0.services.SceneSwitcher;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayDeque;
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
    @FXML
    public Label finishReasonLabel;
    @FXML
    public Label randomEventTextLabel;
    @FXML
    public Label randomEventAcceptDeclineLabel;
    @FXML
    public Label timeIncreaseLabel;
    @FXML
    public Label userMoneyLabel;
    @FXML
    public Label progressLabel;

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
    boolean wPressed = false;
    boolean sPressed = false;
    boolean aPressed = false;
    boolean dPressed = false;
    boolean qPressed = false;
    boolean ePressed = false;
    boolean yPressed = false;
    boolean nPressed = false;
    boolean shiftPressed = false;
    boolean spacePressed = false;

    boolean inMenu = false;
    boolean hasFinishedGame = false;
    boolean hasFinishedRace = false;
    boolean finishedSceneChangeDebounce = false;
    double raceFinishTime = 0d;
    int randomEventID = 0;

    /**
     * Handler for key pressed DOWN events. Records key changes.
     *
     * @param keyEvent The key event to test against.
     */
    public void pressed(KeyEvent keyEvent) {
        switch (keyEvent.getCode()) {
            case W -> wPressed = true;
            case S -> sPressed = true;
            case A -> aPressed = true;
            case D -> dPressed = true;
            case Q -> qPressed = true;
            case E -> ePressed = true;
            case Y -> yPressed = true;
            case N -> nPressed = true;
            case SHIFT -> shiftPressed = true;
            case SPACE -> spacePressed = true;
        }
    }

    /**
     * Handler for key pressed UP events. Records key changes.
     *
     * @param keyEvent The key event to test against.
     */
    public void released(KeyEvent keyEvent) {
        switch (keyEvent.getCode()) {
            case W -> wPressed = false;
            case S -> sPressed = false;
            case A -> aPressed = false;
            case D -> dPressed = false;
            case Q -> qPressed = false;
            case E -> ePressed = false;
            case Y -> yPressed = false;
            case N -> nPressed = false;
            case SHIFT -> shiftPressed = false;
            case SPACE -> spacePressed = false;
        }
    }

    /**
     * Initializer for the Race controller class. Runs load() then the gameLoop() and update() every frame.
     *
     * @param url            JavaFX boilerplate.
     * @param resourceBundle More JavaFX boilerplate.
     */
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

    /**
     * Runs once before the main gameLoop, everything is initialised here.
     */
    private void load() {
        System.out.println("Start of RaceController loading");

        // Check if plane is not null (DO NOT DELETE, useful for debugging when stuff goes very wrong.)
        if (plane == null) {
            throw new RuntimeException("AnchorPane plane cannot be null!");
        }

        // Make a copy of screen size
        this.screenSize = new Vector2(1920, 1080);
        this.screenCenter = new Vector2(screenSize.getX() / 2, screenSize.getY() / 2);

        // Make all the pop-up text-labels invisible
        finishedLabel.setOpacity(0);
        finishSubtextLabel.setOpacity(0);
        finishReasonLabel.setOpacity(0);
        randomEventTextLabel.setOpacity(0);
        randomEventAcceptDeclineLabel.setOpacity(0);
        timeIncreaseLabel.setOpacity(0);

        // Get the first time for nano time
        lastNano = System.nanoTime();

        // Add the gas stations and track
        this.trackRoute = DataParserService.loadRoad(
                MapRouteDataService.getCurrentlyPlayingRoute().toString()
                , plane);
        Leaderboard leaderboard = DataParserService.loadLeaderboard("test");

        // Create the race car
        racecarImage.setImage(new Image(DataServiceController.User.getCurrentCar().getTopImagePath()));
        this.raceCar = new RaceCar(trackRoute.getStartPosition(), 0, plane, racecarImage, this.trackRoute);

        // Update the raceName label text to be the name of the current race
        raceNameLabel.setText(MapRouteDataService.getCurrentlySelectedMap().getName());

        System.out.println("End of RaceController Loading"); // Log the end
    }

    /**
     * Update all the text labels on screen.
     */
    private void updateScreenText() {
        // Physics labels
        this.velocityTextLabel.setText(Math.round(raceCar.getSpeed() / 10) + " km/h");
        this.xy_position.setText("XY: " + Math.round(raceCar.getX()) + " " + Math.round(raceCar.getY()));

        //Stopwatch timer label
        int milliPlace = (int) Math.floor((stopwatchTimer * 100) % 100);
        int secondsPlace = (int) Math.floor(stopwatchTimer % 60);
        int minutesPlace = (int) Math.floor(stopwatchTimer / 60);
        this.stopwatch_label.setText(minutesPlace + ":" + secondsPlace + ":" + milliPlace);
        if (inMenu) {
            stopwatch_label.setTextFill(Color.DARKBLUE);
        } else if (!raceCar.isCarOnTrack() && !raceCar.isAtopGasStation()) {
            stopwatch_label.setTextFill(Color.DARKRED);
        } else {
            stopwatch_label.setTextFill(Color.DARKGRAY);
        }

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

        // Upgrade transparency of timeIncreaseLabel
        if (timeIncreaseLabel.getOpacity() > 0) {
            timeIncreaseLabel.setOpacity(Math.clamp(timeIncreaseLabel.getOpacity() - deltaTime / 10, 0, 1));
        }

        // Update user money
        userMoneyLabel.setText(String.format("Money: %s", DataServiceController.User.getMoney()));

        // Upgrade the user's current progress.
        progressLabel.setText(String.format("Progress %s/%s",raceCar.getRoadProgress(),trackRoute.size()));
    }

    /**
     * Update. Runs every render frame. Everything in the racing game loop is managed here or is called from here.
     *
     * @throws IOException      from the sceneSwitcher. For illegal scene switches.
     * @throws RuntimeException due to an illegal randomEvent. (ngl redundant, useful for debugging)
     */
    private void update() throws IOException, RuntimeException {
        long newNano = System.nanoTime();
        deltaTime = (newNano - lastNano) / 1e9; // Time is seconds since last frame
        lastNano = newNano;
        frameTimes.addLast(deltaTime); // Add to frametime history for fps counter
        if (frameTimes.size() > FPS_SAMPLES) {
            frameTimes.removeFirst();
        }

        handleUserInput(); // Handle the keys being pressed by the user.

        if (!inMenu && !hasFinishedGame) {
            handleRandomEvents();

            if (raceCar.isAtopGasStation() && raceCar.isStationary()) {
                raceCar.pumpFuel(20 * Math.abs(Math.cos(stopwatchTimer)) * deltaTime);
            }

            // Increase the stopwatch
            stopwatchTimer += deltaTime;
            if (!raceCar.isCarOnTrack() && !raceCar.isAtopGasStation()) {
                stopwatchTimer += deltaTime; // Time goes twice as fast when off-roading
            }

            this.raceCar.update(deltaTime); // Update raceCar physics and gameState getter information (for caching)

            // Check if player has run out of fuel
            if (!this.raceCar.doesHaveFuel()) {
                terminateRace("Player has ran out of fuel");
            }

            // Check if player has reached the end of the race
            if (Vector2.distance(raceCar.getPosition(), this.trackRoute.getFinishPosition()) < this.trackRoute.getRoadRadius()) {
                if (!hasFinishedGame) {
                    hasFinishedRace = true;
                    this.raceCar.brake(5);
                    terminateRace("You finished the race!");
                }
            }
        }

        // Update screen information
        updateScreenText();
        updateMapSpriteLocations();
    }

    /**
     * Update the position of all the on scree sprites relative to the car.
     * This is done by subtracting their location from the car and displaying them on the .fxml GUI at their difference from the car.
     */
    private void updateMapSpriteLocations() {
        trackRoute.updateRoadSegements(Vector2.sub(raceCar.getPosition(), screenCenter));
        for (GasStation station : this.trackRoute.getGasStations()) {
            station.updateSpriteScreenLocation(Vector2.sub(raceCar.getPosition(), screenCenter));
        }
    }

    /**
     * Handles the user input. If the player has W pressed go forward. If the PLayer is pressing Y go to the next meny, etc
     *
     * @throws IOException      from the sceneSwitcher. For illegal scene switches.
     * @throws RuntimeException due to an illegal randomEvent. (ngl redundant, useful for debugging)
     */
    public void handleUserInput() throws IOException, RuntimeException {
        if (wPressed) {
            this.raceCar.accelerateForwards(12000.0 * deltaTime);
        }
        if (sPressed) {
            this.raceCar.accelerateForwards(220 * -1.25 * deltaTime);
        }
        if (aPressed) {
            this.raceCar.addTurnAngle(220 * -.014 * deltaTime);
        }
        if (dPressed) {
            this.raceCar.addTurnAngle(220 * +.014 * deltaTime);
        }
        if (qPressed) {
            this.raceCar.addTurnAngle(220 * -.024 * deltaTime);
        }
        if (ePressed) {
            this.raceCar.addTurnAngle(220 * +.024 * deltaTime);
        }
        if (shiftPressed) {
            this.raceCar.brake(220 * .023 * deltaTime);
        }
        if (spacePressed && hasFinishedGame) {
            // Switch scene
            if (!finishedSceneChangeDebounce) {
                System.out.println("Attempting to switch to post race scene");
                finishedSceneChangeDebounce = true;
                spacePressed = false;
                MapRouteDataService.updateToNextStage();
                // if it is the final race switch to the leaderboard
                if(MapRouteDataService.isOnLastStage()){
                    SceneSwitcher.switchToPostRace();
                    DataServiceController.User.addTime(stopwatchTimer);
                }
                // else go to the route
                else{
                SceneSwitcher.switchToRoute();
                DataServiceController.User.addTime(stopwatchTimer);
            }}
        }


        if (inMenu) {
            switch (randomEventID) {
                case 1: // Stranded traveller
                    if (yPressed) {
                        System.out.println("Rescued stranded traveller");
                        timePenalty(5.0, "Stranded traveller");
                        randomEventTextLabel.setOpacity(0);
                        randomEventAcceptDeclineLabel.setOpacity(0);
                        inMenu = false;
                    } else if (nPressed) {
                        System.out.println("Abondoned stranded traveller");

                        randomEventTextLabel.setOpacity(0);
                        randomEventAcceptDeclineLabel.setOpacity(0);
                        inMenu = false;
                    }
                    break;
                case 2: // Broken down
                    if (yPressed) {
                        yPressed = false;
                        double raceCarCost = DataServiceController.User.getCurrentCar().getRepairCost();
                        if (raceCarCost <= DataServiceController.User.getMoney()) {
                            System.out.println("Repaired car");
                            timePenalty(5.0, "Car repair");
                            DataServiceController.User.addMoney((int) -raceCarCost);
                            randomEventTextLabel.setOpacity(0);
                            randomEventAcceptDeclineLabel.setOpacity(0);
                            inMenu = false;
                        } else {
                            System.out.println("Cannot repair car");
                            randomEventAcceptDeclineLabel.setText("| You're broke! | N to retire from race |");
                        }

                    } else if (nPressed) {
                        System.out.println("Retired car");

                        randomEventTextLabel.setOpacity(0);
                        randomEventAcceptDeclineLabel.setOpacity(0);
                        terminateRace("Car broken down. Did not finish.");
                        inMenu = false;
                    }
                    break;
                case 3: // Severe weather
                    if (yPressed) {
                        randomEventTextLabel.setOpacity(0);
                        randomEventAcceptDeclineLabel.setOpacity(0);
                        terminateRace("Severe weather");
                    }
                    break;
                default:
                    throw new RuntimeException(String.format("randomEventID:%s does not exist", randomEventID));
            }
        }
    }

    /**
     * Handles the Random events that can happen during a race.
     */
    public void handleRandomEvents() {
        // Only do random events after 10 seconds, because that would be hella annoying before that.
        if (this.stopwatchTimer > 30 && !inMenu) {
            if (random.nextInt(100000) < 10) {
                randomEventID = 1;

                System.out.println("STRANDED TRAVELLER!");
                System.out.println("Passenger event");
                randomEventTextLabel.setText(String.format(
                        "You have stumbled on a stranded traveller! %s will you lend them a hand?",
                        DataServiceController.User.getName()));
                randomEventAcceptDeclineLabel.setText("| Y to help | N to abandon |");

                inMenu = true;
                randomEventTextLabel.setOpacity(1);
                randomEventAcceptDeclineLabel.setOpacity(1);
                randomEventTextLabel.toFront();
                randomEventAcceptDeclineLabel.toFront();
            }
            if (random.nextInt(200000) < 10) {
                randomEventID = 2;

                System.out.println("Car broken down");
                int raceCarCost = DataServiceController.User.getCurrentCar().getBuyPrice() / 2;
                randomEventTextLabel.setText(String.format(
                        "You have hit a pot hole and broken down! You can repair your car for $%s",
                        raceCarCost)
                );
                randomEventAcceptDeclineLabel.setText("| Y to repair car | N to retire from race |");

                inMenu = true;
                randomEventTextLabel.setOpacity(1);
                randomEventAcceptDeclineLabel.setOpacity(1);
                randomEventTextLabel.toFront();
                randomEventAcceptDeclineLabel.toFront();
            }
            if (random.nextInt(200000) < 10*MapRouteDataService.getCurrentlyPlayingRoute().getWeather().getWeatherDouble()) {
                randomEventID = 3;

                System.out.println("SEVER WEATHER!!!");
                randomEventTextLabel.setText("Severe weather alert! All racers must retire from the race");
                randomEventAcceptDeclineLabel.setText("| Press Y to retire |");

                inMenu = true;
                randomEventTextLabel.setOpacity(1);
                randomEventAcceptDeclineLabel.setOpacity(1);
                randomEventTextLabel.toFront();
                randomEventAcceptDeclineLabel.toFront();
            }
        }
    }

    /**
     * Ends the route and sets the player to DidNotFinish
     *
     * @param reason The reason the player finished I.E "Ran out of gas"
     */
    private void terminateRace(String reason) {
        hasFinishedGame = true;
        raceFinishTime = lastNano / 1e9;
        System.out.println("Player has finished the race with time: " + raceFinishTime + " seconds\nReason:" + reason);

        //Update labels
        finishReasonLabel.setText(reason);
        finishedLabel.setOpacity(1);
        finishSubtextLabel.setOpacity(1);
        finishReasonLabel.setOpacity(1);
    }

    /**
     * Gives the player a time penalty by increasing the time and displaying and initialising a smaller fading message why.
     *
     * @param timePenalty The amount of time the penalty adds. As a double.
     * @param reason      The reason for the penalty. As a string.
     */
    private void timePenalty(double timePenalty, String reason) {
        stopwatchTimer += timePenalty;
        timeIncreaseLabel.setText(reason + String.format(" +%ss", timePenalty));
        timeIncreaseLabel.setOpacity(1);
    }

}
