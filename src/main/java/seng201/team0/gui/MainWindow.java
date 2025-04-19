package seng201.team0.gui;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import seng201.team0.models.*;

import java.io.IOException;

/**
 * Class starts the javaFX application window
 * @author seng201 teaching team
 */
public class MainWindow extends Application {

    /**
     * Opens the gui with the fxml content specified in resources/fxml/main.fxml
     * @param primaryStage The current fxml stage, handled by javaFX Application class
     * @throws IOException if there is an issue loading fxml file
     */

// initialising all the parts
    public static Engine Stock_Engine = new Engine("Stock engine", "stock engine", 0, 0, 0, 1, 1, 1, "location");
    public static Suspension Stock_Suspension = new Suspension("Stock Suspension", "stock Suspension", 0, 0, 0, 1, "location");
    public static Tyres Stock_Tyres = new Tyres("Stock Tyres", "stock Tyres", 0, 0, 0, 1, 1, "location");
    public static Fuel_tanks Stock_Fuel_Tanks = new Fuel_tanks("Stock Fuel tanks", "stock Fuel tanks", 0, 0, 0, 0, "location");
    public static brakes Stock_brakes = new brakes("Stock brakes", "stock brakes", 0, 0, 0, 1, "location");




    @Override
    public void start(Stage primaryStage) throws IOException {
        FXMLLoader baseLoader = new FXMLLoader(getClass().getResource("/fxml/OpeningScreen.fxml"));
        Parent root = baseLoader.load();

        OpeningScreen baseController = baseLoader.getController();
        baseController.init(primaryStage);

        primaryStage.setTitle("SENG201 Example App");
        Scene scene = new Scene(root, 600, 400);
        primaryStage.setScene(scene);
        primaryStage.show();


    }
public static void Init_Go(String Username, int Difficutly) {
        



}
    /**
     * Launches the FXML application, this must be called from another class (in this cass App.java) otherwise JavaFX
     * errors out and does not run
     * @param args command line arguments
     */
    public static void launchWrapper(String [] args) {
        launch(args);
    }



}
