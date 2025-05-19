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
import seng201.team0.services.*;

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
    public Label renderFPSLabel;
    @FXML
    public Label physicsFPSLabel;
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

    AnimationTimer gameLoop;
    private RaceService raceService;
    private LabelService labelService;
    private UserKeyboardInputService userKeyboardInputService;

    /**
     * Handler for key pressed DOWN events. Records key changes.
     *
     * @param keyEvent The key event to test against.
     */
    public void pressed(KeyEvent keyEvent) {
        userKeyboardInputService.keyDown(keyEvent);
    }

    /**
     * Handler for key pressed UP events. Records key changes.
     * @param keyEvent The key event to test against.
     */
    public void released(KeyEvent keyEvent) {
        userKeyboardInputService.keyUp(keyEvent);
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

        // Manage the label service
        this.labelService = new LabelService();
        labelService.addLabel(raceNameLabel, "raceName");
        labelService.addLabel(velocityTextLabel, "velocityText");
        labelService.addLabel(xy_position, "xyPosition");
        labelService.addLabel(fuelLabel, "fuel");
        labelService.addLabel(renderFPSLabel, "renderFPS");
        labelService.addLabel(physicsFPSLabel, "physicsFPS");
        labelService.addLabel(stopwatch_label, "stopwatch");
        labelService.addLabel(finishedLabel, "finished");
        labelService.addLabel(gasDistanceLabel, "gasDistance");
        labelService.addLabel(finishSubtextLabel, "finishSubtext");
        labelService.addLabel(finishReasonLabel, "finishReason");
        labelService.addLabel(randomEventTextLabel, "randomEventText");
        labelService.addLabel(randomEventAcceptDeclineLabel, "randomEventAcceptDecline");
        labelService.addLabel(timeIncreaseLabel, "timeIncrease");
        labelService.addLabel(userMoneyLabel, "userMoney");
        labelService.addLabel(progressLabel, "progress");

        // Innit the UKIS
        this.userKeyboardInputService = new UserKeyboardInputService();

        // Innit the race service
        this.raceService = new RaceService(labelService,userKeyboardInputService,plane,racecarImage
                );

        System.out.println("End of RaceController Loading"); // Log the end
    }


    /**
     * Update. Runs every render frame. Everything in the racing game loop is managed here or is called from here.
     *
     * @throws IOException      from the sceneSwitcher. For illegal scene switches.
     * @throws RuntimeException due to an illegal randomEvent. (ngl redundant, useful for debugging)
     */
    private void update() throws IOException, RuntimeException {
        raceService.update();
    }

}
