package seng201.team0.gui;

import java.io.IOException;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
public class SceneSwitcher {
    private static Stage stage;
    private static Scene scene;
    private static Parent root;
    public static void switchToGarage() throws IOException {
        root = FXMLLoader.load(SceneSwitcher.class.getResource("/fxml/Garage.fxml"));
        stage = new Stage();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

}
