package seng201.team86.RaceSimulation;

import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import seng201.team86.Enums.Material;

public class RoadSegment extends Line2{
    final double radius;
    final double nodeLength;
    private final int road_id;
    private Material material;

    // Sprite/render
    private final Rectangle rectangleSprite;
    private final Circle circle1Sprite;
    private final Circle circle2Sprite;

    public RoadSegment(int road_id, Vector2 pt1, Vector2 pt2, double radius, Material material,
                       Rectangle rectangleSprite, Circle circle1Sprite, Circle circle2Sprite) {
        super(pt1, pt2);
        this.road_id = road_id;
        this.radius = radius;
        this.material = material;
        this.nodeLength = Vector2.distance(pt1, pt2);
        this.rectangleSprite = rectangleSprite;
        this.circle1Sprite = circle1Sprite;
        this.circle2Sprite = circle2Sprite;
        this.updateMaterial(material);
    }

    private void updateMaterial(Material material) {
        this.material = material;
        Color clr = material.getColor();
        this.rectangleSprite.setFill(clr);
        this.circle1Sprite.setFill(clr);
        this.circle1Sprite.setStroke(clr);
        this.circle2Sprite.setFill(clr);
        this.circle2Sprite.setStroke(clr);
    }

    /**
     * checks to see if the given point is on a road or not. used for calculating the cars acceleration and road properties
     * @param location
     * @return
     */
    public boolean isPointOnRoad(Vector2 location){
        double d1 = Vector2.distance(super.pt1, location);
        double d2 = Vector2.distance(super.pt2, location);
        double dl = super.distanceTo(location);

        boolean isOnCircle1 = (d1 <= radius);
        boolean isOnCircle2 = (d2 <= radius);
        boolean isNearLine = (dl <= radius);
        boolean isOnLargeCircle1 = (d1 <= nodeLength);
        boolean isOnLargeCircle2 = (d2 <= nodeLength);

        return (isOnCircle1 || isOnCircle2 ||
                (isNearLine && isOnLargeCircle1&&isOnLargeCircle2));
    }
    public double getDistanceToCentroid(Vector2 location){
        return Vector2.distance(location,super.center);
    }

    /**
     * updates all of the vector points relative to the camera
     * @param cameraLocation
     */
    public void updateSpriteScreenLocation(Vector2 cameraLocation) {
        double midX = (super.pt1.getX() + super.pt2.getX()) / 2 - cameraLocation.getX();
        double midY = (super.pt1.getY() + super.pt2.getY()) / 2 - cameraLocation.getY();
        rectangleSprite.setX(midX - nodeLength / 2);
        rectangleSprite.setY(midY - radius);
        double dx = super.pt2.getX() - super.pt1.getX();
        double dy = super.pt2.getY() - super.pt1.getY();
        double angle = Math.toDegrees(Math.atan2(dy, dx));
        rectangleSprite.setRotate(angle);

        circle1Sprite.setCenterX(super.pt1.getX() - cameraLocation.getX());
        circle1Sprite.setCenterY(super.pt1.getY() - cameraLocation.getY());
        circle2Sprite.setCenterX(super.pt2.getX() - cameraLocation.getX());
        circle2Sprite.setCenterY(super.pt2.getY() - cameraLocation.getY());
    }

    public int getRoad_id(){
        return this.road_id;
    }

    public Material getMaterial(){
        return this.material;
    }
}
