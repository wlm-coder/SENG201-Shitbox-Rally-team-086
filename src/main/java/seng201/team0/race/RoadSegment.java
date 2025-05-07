package seng201.team0.race;

import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;

public class RoadSegment extends Line2{
    final double radius;
    final double nodeLength;
    final String material;

    // Sprite/render
    final Line lineSprite;
    final Circle circle1Sprite;
    final Circle circle2Sprite;

    public RoadSegment(Vector2 pt1, Vector2 pt2, double radius, String material,
        Line lineSprite, Circle circle1Sprite, Circle circle2Sprite
    ) {
        super(pt1, pt2);
        this.radius = radius;
        this.material = material;
        this.nodeLength = Vector2.distance(pt1,pt2);
        this.lineSprite = lineSprite;
        this.circle1Sprite = circle1Sprite;
        this.circle2Sprite = circle2Sprite;
    }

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
    public double getDistanceToCentriod(Vector2 location){
        return Vector2.distance(location,super.center);
    }

    public RoadSegment UpdateSpriteScreenLocation(Vector2 cameraLocation){
        // Update the line's location on screen relative to the car
        this.lineSprite.setStartX(super.pt1.getX() - cameraLocation.getX());
        this.lineSprite.setStartY(super.pt1.getY() - cameraLocation.getY());
        this.lineSprite.setEndX(super.pt2.getX() - cameraLocation.getX());
        this.lineSprite.setEndY(super.pt2.getY() - cameraLocation.getY());

        // Update the two circle's locations (at the end of the road) relative to the car.
        this.circle1Sprite.setCenterX(super.pt1.getX() - cameraLocation.getX());
        this.circle1Sprite.setCenterY(super.pt1.getY() - cameraLocation.getY());
        this.circle2Sprite.setCenterX(super.pt2.getX() - cameraLocation.getX());
        this.circle2Sprite.setCenterY(super.pt2.getY() - cameraLocation.getY());
        return this;
    }
}
