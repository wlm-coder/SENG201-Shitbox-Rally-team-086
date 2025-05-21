package seng201.team86.services;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import seng201.team86.Controllers.OpeningScreen;

import java.io.IOException;
/**
 * Launches the FXML application, this is called from App.java
 * errors out and does not run
 *
 * @param args command line arguments
 */
public class ShitboxRallyInitialiser extends Application {

    @Override
    public void start(Stage primaryStage) throws IOException {
        FXMLLoader baseLoader = new FXMLLoader(getClass().getResource("/fxml/OpeningScreen.fxml"));
        Parent root = baseLoader.load();

        OpeningScreen baseController = baseLoader.getController();
        baseController.init(primaryStage);
        SceneSwitcher.setPrimaryStage(primaryStage); // Parse the primaryStage for the scene switcher to use.

        // Setup the scene and main window.
        primaryStage.setTitle("Shitbox Rally");
        Scene scene = new Scene(root, 1920, 1080);
        primaryStage.setFullScreen(false);
        primaryStage.setScene(scene);
        primaryStage.show();
    }
    public static void launchWrapper(String[] args) {
        System.out.println("Starting app...");
        System.out.println("The current working dir: " + System.getProperty("user.dir"));
        launch(args);
    }


}
