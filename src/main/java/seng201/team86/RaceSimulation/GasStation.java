package seng201.team86.RaceSimulation;

import javafx.scene.layout.AnchorPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

/**
 * Gas station class. Stores the position, and sprite for gas stations.
 * Also had a helper method for checking if a Vector2 location (such as the RaceCar) is on top of the GasStation.
 */
public class GasStation {

    private Vector2 position;
    private Rectangle rectangleSprite1;
    private Rectangle rectangleSprite2;
    private double width;  // world‐space width of the station
    private AnchorPane plane;  // parent container for sprites

    /**
     * Gas station init
     * @param position The position of the gas station
     * @param width The width of the gas station in game
     * @param plane The JavaFX game plane to parent the sprite to.
     */
    public GasStation(Vector2 position, double width, AnchorPane plane) {
        this.position = position;
        this.width = width;
        this.plane = plane;

        // create two layered rectangles for visual effect
        double size1 = width * 0.9;
        rectangleSprite1 = new Rectangle(0, 0, size1, size1);
        rectangleSprite1.setFill(Color.DARKRED);
        rectangleSprite1.toBack();

        rectangleSprite2 = new Rectangle(0, 0, width, width);
        rectangleSprite2.setFill(Color.RED);
        rectangleSprite2.toBack();

        // add sprites to the pane
        plane.getChildren().addAll(rectangleSprite1, rectangleSprite2);
    }

    /**
     * Checks if a position is within the bounds of the gas station
     * @param pos The position in question to test
     * @return Boolean: True if position is within the bounds, False if outside of the bounds.
     */
    public boolean isPositionOnGasStation(Vector2 pos) {
        double half = width / 2.0;
        return (position.getX() - half < pos.getX() &&
                position.getX() + half > pos.getX() &&
                position.getY() - half < pos.getY() &&
                position.getY() + half > pos.getY());
    }

    /**
     * Updates this station's sprites so that they appear in the correct place
     * on‐screen relative to the camera.
     *
     * @param cameraLocation the top‐left world coordinate of the viewport
     */
    public void updateSpriteScreenLocation(Vector2 cameraLocation) {
        // center origin of sprites
        double halfW1 = rectangleSprite1.getWidth()  / 2.0;
        double halfH1 = rectangleSprite1.getHeight() / 2.0;
        double halfW2 = rectangleSprite2.getWidth()  / 2.0;
        double halfH2 = rectangleSprite2.getHeight() / 2.0;

        // compute screen coordinates
        double screenX = position.getX() - cameraLocation.getX();
        double screenY = position.getY() - cameraLocation.getY();

        // position both sprites centered on station position
        rectangleSprite1.setX(screenX - halfW1);
        rectangleSprite1.setY(screenY - halfH1);
        rectangleSprite2.setX(screenX - halfW2);
        rectangleSprite2.setY(screenY - halfH2);
    }

    public Vector2 getPosition() {
        return position;
    }
}
