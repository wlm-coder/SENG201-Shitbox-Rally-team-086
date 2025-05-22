package seng201.team86.services;

import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.paint.Color;
import seng201.team86.RaceSimulation.*;

import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Random;


/**
 * Controls all of the backend for the raceCar  Controller.
 * so it will change the car image, set up the points correctly and check for random events.
 */

public class RaceService {
    // References to other services
    private final LabelService labelService;
    private final UserKeyboardInputService userKeyboardInputService;
    private final Random randomizer = new Random(); // This is in services due to the nature of its use.

    private final AnchorPane plane;
    private final ImageView racecarImage;

    // Physics objects
    private final RaceCar raceCar;
    private final Road trackRoute;

    // Game states
    private int randomEventID = 0;
    private boolean inMenu = false;

    // Time
    private double deltaRenderTime;
    private double deltaPhysicsTime;
    private double lastRenderNano;
    private double lastPhysicsNano;
    private double physicsClockTime;
    private static final int RENDER_FPS_SAMPLES = 200;
    private static final int PHYSICS_FPS_SAMPLES = 200;
    private final ArrayDeque<Double> renderFrameTimes = new ArrayDeque<>(RENDER_FPS_SAMPLES);
    private final ArrayDeque<Double> physicsFrameTimes = new ArrayDeque<>(PHYSICS_FPS_SAMPLES);
    double stopwatchTimer = 0; // The timer for the currently playing user's time.

    // GUI
    private Vector2 screenSize = new Vector2(1920, 1080);
    private Vector2 screenCenter = new Vector2(screenSize.getX() / 2, screenSize.getY() / 2);

    //Finished information
    private double raceFinishTime = 0d;
    private boolean finishedSceneChangeDebounce = false;
    private boolean hasFinishedGame = false;
    private boolean hasFinishedRace = false;
    private boolean hasBrokenDown = false;


    /**
     * Initialise RaceService. It init all the attributes and then runs load(). See load() for more info on load()
     * But in short this class inits all the attributes and load() setups up everything before the first run
     *
     * @param labelService label service for all the name labels
     * @param UIS          The user input service for managing which keys are currently being pressed.
     */
    public RaceService(
            LabelService labelService, UserKeyboardInputService UIS, AnchorPane plane, ImageView racecarImage
    ) {
        this.labelService = labelService;
        this.userKeyboardInputService = UIS;
        this.plane = plane;
        this.racecarImage = racecarImage;

        // Get the first time for nano time
        lastRenderNano = System.nanoTime() / 1e9;
        lastPhysicsNano = System.nanoTime() / 1e9;
        physicsClockTime = System.nanoTime() / 1e9;

        // Add the gas stations and track
        this.trackRoute = DataParserService.loadRoad(
                MapRouteDataService.getCurrentlyPlayingRoute().toString()
                , plane);

        // Create the race car
        racecarImage.setImage(new Image(DataServiceController.User.getCurrentCar().getTopImagePath()));

        Double lookDirection = Vector2.lookAngle(trackRoute.getStartPosition(),trackRoute.getSecondPosition());
        this.raceCar = new RaceCar(trackRoute.getStartPosition(), lookDirection, plane, racecarImage, this.trackRoute);

        this.load();
    }

    private void load() {
        // Update the raceName label text to be the name of the current race

        labelService.updateLabelText("raceName", MapRouteDataService.getCurrentlySelectedMap().getName());

        // Make all the pop-up text-labels invisible
        labelService
                .setOpacity("finished", 0)
                .setOpacity("finished", 0)
                .setOpacity("finishSubtext", 0)
                .setOpacity("finishReason", 0)
                .setOpacity("randomEventText", 0)
                .setOpacity("randomEventAcceptDecline", 0)
                .setOpacity("timeIncrease", 0);
    }

    public void update() throws IOException {
        double physicFrameStepSize = (double) 1 / 60;
        double newNano = (System.nanoTime() / 1e9);
        deltaRenderTime = newNano - lastRenderNano;
        lastRenderNano = newNano;

        handleUserRenderInput();

        // If it has been 1/30 seconds since last physics frame, do a new physics frame.
        if (physicsClockTime + physicFrameStepSize < newNano) {
            handleUserPhysicInput();
            deltaPhysicsTime = newNano - lastPhysicsNano;
            lastPhysicsNano = newNano;
            physicsClockTime += physicFrameStepSize;
            // Update the frametime history
            if (physicsFrameTimes.size() > PHYSICS_FPS_SAMPLES) {
                physicsFrameTimes.removeFirst();
            }
            if (!inMenu) {
                updatePhysics();
            }
        }
        // Update the frametime history
        if (renderFrameTimes.size() > RENDER_FPS_SAMPLES) {
            renderFrameTimes.removeFirst();
        }
        updateRender();

    }

    public void updateRender() {
        updateMapSpriteLocations();
        updateScreenText();

    }

    public void updatePhysics() {
        if (!hasFinishedGame) {
            handleRandomEvents();
            handleGasStations();
            updateStopWatch();

            // Update raceCar physics and gameState getter information (for caching)
            this.raceCar.update(deltaPhysicsTime);

            // Check if player has run out of fuel
            if (!this.raceCar.doesHaveFuel()) {
                terminateRace("Ran out of fuel");
            }

            // Check if player has reached the end of the race
            if (Vector2.distance(raceCar.getPosition(), this.trackRoute.getFinishPosition()) < this.trackRoute.getRoadRadius()) {
                if (!hasFinishedGame) {
                    hasFinishedRace = true;
                    this.raceCar.brake(5);
                    terminateRace("");
                }
            }
        }
    }

    /**
     * Increase the stopwatch
     */
    private void updateStopWatch() {
        stopwatchTimer += deltaPhysicsTime;
        if (!raceCar.isCarOnTrack() && !raceCar.isAtopGasStation()) {
            stopwatchTimer += deltaPhysicsTime; // Time goes twice as fast when off the track
        }
    }

    /**
     * Handle all game logic with regard to gas stations
     */
    private void handleGasStations() {
        if (raceCar.isAtopGasStation() && raceCar.isStationary()) {
            raceCar.pumpFuel(20 * Math.abs(Math.cos(stopwatchTimer)) * deltaPhysicsTime);
        }
    }


    /**
     * Update all the text labels on screen.
     */
    private void updateScreenText() {
        // Physics labels
        labelService.updateLabelText("velocityText", Math.round(raceCar.getSpeed() / 10) + " km/h")
                .updateLabelText("xyPosition",
                        "XY: " + Math.round(raceCar.getX()) + " " + Math.round(raceCar.getY()));

        //Stopwatch timer label
        int milliPlace = (int) Math.floor((stopwatchTimer * 100) % 100);
        int secondsPlace = (int) Math.floor(stopwatchTimer % 60);
        int minutesPlace = (int) Math.floor(stopwatchTimer / 60);
        labelService.updateLabelText("stopwatch", minutesPlace + ":" + secondsPlace + ":" + milliPlace);
        if (inMenu) {
            labelService.getLabel("stopwatch").setTextFill(Color.DARKBLUE);
        } else if (!raceCar.isCarOnTrack() && !raceCar.isAtopGasStation()) {
            labelService.getLabel("stopwatch").setTextFill(Color.DARKRED);
        } else {
            labelService.getLabel("stopwatch").setTextFill(Color.DARKGRAY);
        }

        // Manage the fuel label
        double fuel = raceCar.getCurrentFuel();
        double maxFuel = raceCar.getMAX_FUEL();
        labelService.updateLabelText("fuel", Math.round(fuel) + "/" + Math.round(maxFuel) + " L");
        if (fuel > maxFuel * .5) {
            labelService.setFill("fuel", Color.rgb(87, 87, 87));
        } else if (fuel > maxFuel * .15) {
            labelService.setFill("fuel", Color.DARKGOLDENROD);
        } else {
            labelService.setFill("fuel", Color.DARKRED);
        }
        // Manage fuel distance label
        labelService.updateLabelText("gasDistance", String.format("Closest Gas: %.1f km", raceCar.getDistanceToGasStation() / 1000));

        // Update render fps label
        double avgRenderDelta = renderFrameTimes.stream()
                .mapToDouble(Double::doubleValue)
                .average()
                .orElse(deltaRenderTime);  // fallback
        double avgRenderFps = 1.0 / avgRenderDelta;
        labelService.updateLabelText("renderFPS", String.format("Render FPS: %.1f", avgRenderFps));

        // Update physics fps label
        double avgPhysicsDelta = physicsFrameTimes.stream()
                .mapToDouble(Double::doubleValue)
                .average()
                .orElse(deltaPhysicsTime);  // fallback
        double avgPhysicsFps = 1.0 / avgPhysicsDelta;
        labelService.updateLabelText("physicsFPS", String.format("Physics FPS: %.1f", avgPhysicsFps));

        // Upgrade transparency of timeIncreaseLabel
        Label timeIncreaseLabel = labelService.getLabel("timeIncrease");
        if (timeIncreaseLabel.getOpacity() > 0) {
            timeIncreaseLabel.setOpacity(Math.clamp(timeIncreaseLabel.getOpacity() - deltaRenderTime / 10, 0, 1));
        }

        // Update user money
        labelService.updateLabelText("userMoney", String.format("Money: %s", DataServiceController.User.getMoney()));

        // Upgrade the user's current progress.
        labelService.updateLabelText("progress", String.format("Progress %s/%s", raceCar.getRoadProgress(), trackRoute.size()));
    }

    /**
     * Update the position of all the on scree sprites relative to the car.
     * This is done by subtracting their location from the car and displaying them on the .fxml GUI at their difference from the car.
     */
    public void updateMapSpriteLocations() {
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
    public void handleUserRenderInput() throws IOException, RuntimeException {
        if (userKeyboardInputService.isKeyPressed("SPACE") && hasFinishedGame) {
            // Switch scene
            if (!finishedSceneChangeDebounce) {
                System.out.println("Attempting to switch scene");
                finishedSceneChangeDebounce = true;
                userKeyboardInputService.keyUp("SPACE");
                handleSceneSwitching();
            }
        }
        if (inMenu) {
            switch (randomEventID) {
                case 1: // Stranded traveller
                    if (userKeyboardInputService.isKeyPressed("Y")) {
                        System.out.println("Rescued stranded traveller");
                        timePenalty(5.0, "Stranded traveller: +500 coins");
                        labelService
                                .setOpacity("randomEventText", 0)
                                .setOpacity("randomEventAcceptDecline", 0);
                        inMenu = false;
                        DataServiceController.User.addMoney(500);
                    } else if (userKeyboardInputService.isKeyPressed("N")) {
                        System.out.println("Abondoned stranded traveller");
                        labelService
                                .setOpacity("randomEventText", 0)
                                .setOpacity("randomEventAcceptDecline", 0);
                        inMenu = false;
                    }
                    break;
                case 2: // Broken down
                    if (userKeyboardInputService.isKeyPressed("Y")) {
                        userKeyboardInputService.keyDown("Y");
                        double raceCarCost = DataServiceController.User.getCurrentCar().getRepairCost();
                        if (raceCarCost <= DataServiceController.User.getMoney()) {
                            System.out.println("Repaired car");
                            timePenalty(5.0, "Car repaired - +5 seconds");
                            DataServiceController.User.getCurrentCar().fixCar();
                            DataServiceController.User.addMoney((int) -raceCarCost);
                            labelService
                                    .setOpacity("randomEventText", 0)
                                    .setOpacity("randomEventAcceptDecline", 0);
                            inMenu = false;
                        } else {
                            System.out.println("Cannot repair car");
                            labelService.updateLabelText("randomEventAcceptDecline", "| You're broke! | N to retire from race |");
                        }

                    } else if (userKeyboardInputService.isKeyPressed("N")) {
                        System.out.println("Retired car");
                        labelService
                                .setOpacity("randomEventText", 0)
                                .setOpacity("randomEventAcceptDecline", 0);
                        terminateRace("Car broken down. Did not finish.");
                        inMenu = false;
                        hasBrokenDown = true;
                    }
                    break;
                case 3: // Severe weather
                    if (userKeyboardInputService.isKeyPressed("Y")) {
                        labelService
                                .setOpacity("randomEventText", 0)
                                .setOpacity("randomEventAcceptDecline", 0);
                        terminateRace("Severe weather");
                    }
                    break;
                default:
                    throw new RuntimeException(String.format("randomEventID:%s does not exist", randomEventID));
            }
        }
    }

    /**
     * Handles switching to the next scene and deciding which scene to switch to.
     *
     * @throws IOException from the sceneSwitcher. For illegal scene switches.
     */
    private void handleSceneSwitching() throws IOException {
        MapRouteDataService.updateToNextStage();

        // For random events
        boolean severeWeatherOccurred = (randomEventID == 3);
        boolean brokenDownOccurred = ((randomEventID == 2) && hasBrokenDown);

        if (!raceCar.doesHaveFuel()) { // Player runs out of fuel
            DataServiceController.User.addTime(9999);
            SceneSwitcher.switchToPostRace();
        } else if (brokenDownOccurred || severeWeatherOccurred) { // Player finished due to random event
            DataServiceController.User.addTime(9999);
            SceneSwitcher.switchToPostRace();
        } else if (MapRouteDataService.isOnLastStage()) { // Player made at to the last race route/stage
            DataServiceController.User.addTime(stopwatchTimer);
            SceneSwitcher.switchToPostRace();
        } else { // Player finished race go to next route/stage
            // else go to the route
            DataServiceController.User.addTime(stopwatchTimer);
            SceneSwitcher.switchToRoute();
        }
    }

    public void handleUserPhysicInput() {
        if (userKeyboardInputService.isKeyPressed("W")) {
            this.raceCar.accelerateForwards(60000.0 * deltaPhysicsTime);
        }
        if (userKeyboardInputService.isKeyPressed("S")) {
            this.raceCar.accelerateForwards(-20000.0* deltaPhysicsTime);
        }
        if (userKeyboardInputService.isKeyPressed("A")) {
            this.raceCar.addTurnAngle(220 * -.010 * deltaPhysicsTime);
        }
        if (userKeyboardInputService.isKeyPressed("D")) {
            this.raceCar.addTurnAngle(220 * +.010 * deltaPhysicsTime);
        }
        if (userKeyboardInputService.isKeyPressed("Q")) {
            this.raceCar.addTurnAngle(220 * -.024 * deltaPhysicsTime);
        }
        if (userKeyboardInputService.isKeyPressed("E")) {
            this.raceCar.addTurnAngle(220 * +.024 * deltaPhysicsTime);
        }
        if (userKeyboardInputService.isKeyPressed("SHIFT")) {
            this.raceCar.brake(200 * .023 * deltaPhysicsTime);
        }
    }

    /**
     * Handles the Random events that can happen during a race.
     */
    public void handleRandomEvents() {
        // Only do random events after 10 seconds, because that would be hella annoying before that.
        if (this.stopwatchTimer > 30 && !inMenu) {
            if (randomizer.nextInt(50000) < 10) {
                randomEventID = 1;
                System.out.println("Passenger event");
                labelService.updateLabelText("randomEventText", String.format(
                                "You have stumbled on a stranded traveller! %s will you lend them a hand?",
                                DataServiceController.User.getName()))
                        .updateLabelText("randomEventAcceptDecline", "| Y to help | N to abandon |");
                inMenu = true;
                labelService
                        .setOpacity("randomEventText", 1)
                        .setOpacity("randomEventAcceptDecline", 1)
                        .toFront("randomEventText")
                        .toFront("randomEventAcceptDecline");
            }
            if (randomizer.nextInt(100000) < 15 * DataServiceController.User.getCurrentCar().getBaseReliability()) {
                randomEventID = 2;
                System.out.println("Car broken down");
                int raceCarCost = DataServiceController.User.getCurrentCar().getRepairCost();
                DataServiceController.User.getCurrentCar().breakDownCar();
                labelService
                        .updateLabelText("randomEventText", String.format(
                                "You have hit a pot hole and broken down! You can repair your car for $%s",
                                raceCarCost))
                        .updateLabelText("randomEventAcceptDecline",
                                "| Y to repair car | N to retire from race |");

                inMenu = true;
                labelService
                        .setOpacity("randomEventText", 1)
                        .setOpacity("randomEventAcceptDecline", 1)
                        .toFront("randomEventText")
                        .toFront("randomEventAcceptDecline");
            }

            int difficulty = DataServiceController.User.getDifficulty(); // 1-3
            if (randomizer.nextInt(100000 / difficulty) < 10 * MapRouteDataService.getCurrentlyPlayingRoute().getWeather().getWeatherDouble()) {
                randomEventID = 3;

                System.out.println("SEVER WEATHER!!!");
                labelService.updateLabelText("randomEventText", "Severe weather alert! All racers must retire from the race")
                        .updateLabelText("randomEventAcceptDecline", "| Press Y to retire |")
                        .setOpacity("randomEventText", 1)
                        .setOpacity("randomEventAcceptDecline", 1)
                        .toFront("randomEventText")
                        .toFront("randomEventAcceptDecline");

                inMenu = true;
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
        raceFinishTime = lastPhysicsNano;
        System.out.println("Player has finished the race with time: " + raceFinishTime + " seconds\nReason:" + reason);

        DataServiceController.User.setRaceFinishReason(reason);


        //Update labels
        labelService.updateLabelText("finishReason", reason)
                .setOpacity("finished", 1)
                .setOpacity("finishSubtext", 1)
                .setOpacity("finishReason", 1);
    }


    /**
     * Gives the player a time penalty by increasing the time and displaying and initialising a smaller fading message why.
     *
     * @param timePenalty The amount of time the penalty adds. As a double.
     * @param reason      The reason for the penalty. As a string.
     */
    private void timePenalty(double timePenalty, String reason) {
        stopwatchTimer += timePenalty;
        labelService.updateLabelText("timeIncrease", reason + String.format(" +%ss", timePenalty))
                .setOpacity("timeIncrease", 1);
    }
}
