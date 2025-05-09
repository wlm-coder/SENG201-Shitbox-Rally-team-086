package seng201.team0.gui;

import java.io.IOException;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.event.Event;
public class SceneSwitcher {
    //HOW THIS WORKS: copy and paste the code, swap the name and the FXML directory to what you want, and put "(Stage)((Node)event.getSource()).getScene().getWindow()" as the import on the other side(VERY IMPORTANT)
    // if you dont it will just create a new window instead of replacing it
    private static Stage stage;
    private static Scene scene;
    private static Parent root;
    public static void switchToGarage(Stage Import) throws IOException {
        root = FXMLLoader.load(SceneSwitcher.class.getResource("/fxml/Garage.fxml"));
        stage = Import;
        scene = new Scene(root, 1920, 1080);
        stage.setFullScreen(true);
        stage.setResizable(false);
        stage.setScene(scene);
        stage.show();
    }

    public static void switchToRace(Stage Import) throws IOException {
        root = FXMLLoader.load(SceneSwitcher.class.getResource("/fxml/race.fxml"));
        stage = Import;

        scene = new Scene(root, 1920, 1080);
        stage.setFullScreen(true);
        stage.setResizable(false);
        stage.setScene(scene);
        stage.show();
    }
}
