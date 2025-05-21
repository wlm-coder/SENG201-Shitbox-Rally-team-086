package seng201.team86.services;

import java.io.IOException;

import javafx.event.EventHandler;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.input.KeyEvent;
import javafx.stage.Stage;
import seng201.team86.Controllers.RaceSimulationController;
/**HOW THIS WORKS: copy and paste the code, swap the name and the FXML directory to what you want
 /*all of these methods are pretty self explanatory, so just follow what they say
 @author sam
 */
public class SceneSwitcher {

    private static Stage stage;
    private static Scene scene;
    private static Parent root;
    private static Stage primaryStage;

    public static void switchToGarage() throws IOException {
        //switches to garage
        root = FXMLLoader.load(SceneSwitcher.class.getResource("/fxml/Garage.fxml"));

        stage = primaryStage;
        scene = new Scene(root, 1920, 1080);
        stage.setResizable(false);
        stage.setFullScreen(true);
        scene.setRoot(root);
        stage.setScene(scene);
        stage.show();
    }

    public static void switchToRace() throws IOException {
        //switches to the fun race bit
        System.out.println("Loading race scene");
        FXMLLoader fxmlLoader = new FXMLLoader(SceneSwitcher.class.getResource("/fxml/Race.fxml"));
        root = fxmlLoader.load(); // Load root via the FXMLLoader instance
        stage = primaryStage;

        scene = new Scene(root, 1920, 1080);
        stage.setFullScreen(true);
        stage.setResizable(false);

        RaceSimulationController raceController = fxmlLoader.getController();

        scene.setOnKeyPressed(new EventHandler<KeyEvent>() {
            @Override
            public void handle(KeyEvent keyEvent) {
                raceController.pressed(keyEvent);
            }
        });

        scene.setOnKeyReleased(new EventHandler<KeyEvent>() {
            @Override
            public void handle(KeyEvent keyEvent) {
                raceController.released(keyEvent);
            }
        });

        scene.setRoot(root);
        stage.setScene(scene);
        stage.show();

    }
    public static void switchToPostRace() throws IOException {
        //switches to garage
        root = FXMLLoader.load(SceneSwitcher.class.getResource("/fxml/PostRace.fxml"));
        stage = primaryStage;
        scene = new Scene(root, 1920, 1080);
        stage.setFullScreen(true);
        stage.setResizable(false);
        scene.setRoot(root);
        stage.setScene(scene);
        stage.show();
        System.out.println("End of switchToPostRace");
    }
    public static void switchToMap() throws IOException {
        //switches to garage
        root = FXMLLoader.load(SceneSwitcher.class.getResource("/fxml/MapScreen.fxml"));
        stage = primaryStage;
        scene = new Scene(root, 1920, 1080);
        stage.setFullScreen(true);
        stage.setResizable(false);
        scene.setRoot(root);
        stage.setScene(scene);
        stage.show();
    }
    public static void switchToRoute() throws IOException {
        //switches to garage
        System.out.println("Switching to route");
        root = FXMLLoader.load(SceneSwitcher.class.getResource("/fxml/RouteScreen.fxml"));
        stage = primaryStage;
        scene = new Scene(root, 1920, 1080);
        stage.setFullScreen(true);
        stage.setResizable(false);
        scene.setRoot(root);
        stage.setScene(scene);
        stage.show();
    }
    public static void switchToGameOver() throws IOException {
        //switches to garage
        root = FXMLLoader.load(SceneSwitcher.class.getResource("/fxml/GameOverScreen.fxml"));

        stage = primaryStage;
        scene = new Scene(root, 1920, 1080);
        stage.setResizable(false);
        stage.setFullScreen(true);
        scene.setRoot(root);
        stage.setScene(scene);
        stage.show();
    }
    public static void switchToTutorial() throws IOException {
        //switches to garage
        root = FXMLLoader.load(SceneSwitcher.class.getResource("/fxml/Tutorial.fxml"));

        stage = primaryStage;
        scene = new Scene(root, 1920, 1080);
        stage.setResizable(false);
        stage.setFullScreen(true);
        scene.setRoot(root);
        stage.setScene(scene);
        stage.show();
    }
    public static void setPrimaryStage(Stage primaryStage) {
        SceneSwitcher.primaryStage = primaryStage;
    }
}
