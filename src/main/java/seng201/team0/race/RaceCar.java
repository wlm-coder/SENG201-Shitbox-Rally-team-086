package seng201.team0.race;

import javafx.scene.Node;
import javafx.scene.layout.AnchorPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.scene.shape.Rectangle;

public class RaceCar {
    // Other stuff references (reduce arguements in methods)
    private final Road road;

    //Basic physics
    private final double radius;
    private final double mass;
    private final double traction;
    private Vector2 position;
    private Vector2 velocity;
    private Vector2 acceleration;
    private RoadSegment furthestTraveledRoad;

    // Shapes
    private Rectangle sprite;
    private Line velocityXDebugLine;
    private Line velocityYDebugLine;
    private Line LookDirectionDebugLine;

    double centerX;
    double centerY;

    // Drifting
    private double frontAngle;
    private double currentSurfaceFriction = 1.0;
    private double requestedLongitudinalAccel = 0.0;
    private static final double BASE_MAX_ACCEL = 10.0;
    private static final double GRIP_FACTOR = 10.0;

    public RaceCar(double radius, double mass, Vector2 position, double angle, double traction, AnchorPane plane, Road road) {
        this.radius = radius;
        this.mass = mass;
        this.traction = traction;
        this.position = new Vector2(position);
        this.velocity = new Vector2(0, 0);
        this.acceleration = new Vector2(0, 0);
        this.frontAngle = angle;

        this.road = road;
        this.furthestTraveledRoad = road.getRoadSegment(0);

        centerX = plane.getMaxWidth()/2;
        centerY = plane.getMaxHeight()/2;

        double width = 60; double height = 32;

        this.sprite = new Rectangle(centerX-width/2,centerY-height/2,width,height); // x, y, width, height
        this.sprite.setFill(Color.LIGHTBLUE);

        this.velocityXDebugLine = new Line(centerX,centerY,0,0);
        this.velocityYDebugLine = new Line(centerX,centerY,0,0);
        this.LookDirectionDebugLine = new Line(centerX,centerY,0,0);
        this.velocityXDebugLine.setStroke(Color.RED);
        this.velocityYDebugLine.setStroke(Color.RED);
        this.LookDirectionDebugLine.setStroke(Color.BLUE);
        plane.getChildren().addAll(this.sprite,velocityXDebugLine,velocityYDebugLine,LookDirectionDebugLine);
    }

    public RaceCar updateSpriteRotation() {
        this.sprite.setRotate(this.frontAngle*360/(Math.TAU));
        this.velocityXDebugLine.setStartX(centerX);
        this.velocityYDebugLine.setStartX(centerX);
        this.LookDirectionDebugLine.setStartX(centerX);
        this.velocityXDebugLine.setStartY(centerY);
        this.velocityYDebugLine.setStartY(centerY);
        this.LookDirectionDebugLine.setStartY(centerY);

        this.velocityXDebugLine.setEndX(centerX+10*velocity.getX());
        this.velocityYDebugLine.setEndX(centerX);
        this.LookDirectionDebugLine.setEndX(centerX+10*Vector2.fromAngle(frontAngle,10).getX());
        this.velocityXDebugLine.setEndY(centerY);
        this.velocityYDebugLine.setEndY(centerY+10*velocity.getY());
        this.LookDirectionDebugLine.setEndY(centerY+10*Vector2.fromAngle(frontAngle,10).getY());
        return this;
    }

    public double getRadius() {
        return radius;
    }

    public double getX() {
        return position.getX();
    }

    public double getY() {
        return position.getY();
    }

    public double getFrontAngle() {
        return frontAngle;
    }

    public void setFrontAngle(double frontAngle) {
        this.frontAngle = frontAngle % (2 * Math.PI);
    }

    public void addFrontAngle(double offset) {
        this.frontAngle = (frontAngle + offset) % (2 * Math.PI);
    }

    public void setSurfaceFriction(double friction) {
        this.currentSurfaceFriction = friction;
    }

    public void accelerateForwards(double accelMagnitude) {
        requestedLongitudinalAccel = accelMagnitude;
    }

    public void brake(double decelMagnitude) {
        requestedLongitudinalAccel = -decelMagnitude;
    }

    public void update(double deltaTime) {
        Vector2 F = Vector2.fromAngle(frontAngle, 1.0); // What direction is the front?

        // Forward acceleration: scalar -> Vector
        Vector2 a_long_desired = new Vector2(F.getX() * requestedLongitudinalAccel, F.getY() * requestedLongitudinalAccel);

        Vector2 a_desired = a_long_desired;
        double max_accel = traction * currentSurfaceFriction * BASE_MAX_ACCEL;
        double driftCoefficient = getDriftCoefficient();
        double effective_max_accel = max_accel * (1.0 - driftCoefficient * 0.8);
        double a_desired_mag = a_desired.magnitude();
        if (a_desired_mag > effective_max_accel) {
            double scale = effective_max_accel / a_desired_mag;
            acceleration.set(a_desired.getX() * scale, a_desired.getY() * scale);
        } else {
            acceleration.set(a_desired);
        }
        velocity.move(acceleration.getX() * deltaTime, acceleration.getY() * deltaTime);
        velocity.scale(1-.01*deltaTime);
        position.move(velocity.getX() * deltaTime, velocity.getY() * deltaTime);
        requestedLongitudinalAccel = 0.0;
        acceleration.set(0,0);

        // Check if the car has reached the next road segment
        RoadSegment closestRoad = this.road.getClosestRoadToPosition(this.position);
        if (closestRoad.getRoad_id() == this.furthestTraveledRoad.getRoad_id() + 1) {
            this.furthestTraveledRoad = closestRoad;
            System.out.println("Car is now at road: " + closestRoad.getRoad_id());
        }
    }

    public double getDriftCoefficient() {
        // Calcualte the drifting coeffecient to reduce maximum acceleration (Get the speed in which tyres spin out)
        double speed = getSpeed();
        if (speed < 1e-6) {
            return 0;
        }
        Vector2 F = Vector2.fromAngle(frontAngle, 1.0);
        double cross = velocity.dot(F);
        return Math.abs(cross) / speed;
    }

    public Vector2 getPosition(){
        return position;
    }

    public double getSpeed() {
        return velocity.magnitude();
    }

    public Node getSprite() {
        return sprite;
    }

    public void setFurthestTraveledRoad(RoadSegment furthestTraveledRoad) {
        this.furthestTraveledRoad = furthestTraveledRoad;
    }

    public RoadSegment getFurthestTraveledRoad() {
        return this.furthestTraveledRoad;
    }
}