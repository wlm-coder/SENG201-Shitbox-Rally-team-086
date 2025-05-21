package seng201.team86.RaceSimulation;

import javafx.scene.Node;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import seng201.team86.Enums.Material;
import seng201.team86.services.DataServiceController;
import seng201.team86.CarParts.Car;

public class RaceCar {
    // Other stuff references (reduce arguements in methods)
    private final Road road;

    //Basic physics
    private final double radius;
    private final double mass;
    private Vector2 position;
    private Vector2 velocity;
    private Vector2 acceleration;
    private RoadSegment furthestTraveledRoad;
    private RoadSegment currentRoadSegment = null;

    // Car stats (From DataServiceController)
    double fuelEffeciency;

    // Rotational Physics
    private double frontAngle;
    private double angularVelocity = 0;

    // Shapes
    private ImageView sprite;
    private Line velocityXDebugLine;
    private Line velocityYDebugLine;
    private Line LookDirectionDebugLine;

    double centerX;
    double centerY;

    // Drifting
    private double currentSurfaceTractionCoeffecient = 1.0;
    private double requestedLongitudinalAccel = 0.0;
    private final double baseMaxAccelerationMultiplier;
    private final double vehicleTractionOnRoad;
    private final double vehicleTractionOffRoad;
    private final double hanlding;
    private final double baseMaxSpeed;
    private final double brakingMultiplier;

    private final double MAX_FUEL;
    private double currentFuel;

    private boolean atopGasStation = false;
    private double distanceToGasStation = -1;

    private int roadProgress;


    /**
     * The RaceCar
     * @param position
     * @param angle
     * @param plane
     * @param racecar_image
     * @param road
     */
    public RaceCar(Vector2 position, double angle,
                   AnchorPane plane, ImageView racecar_image, Road road) {

        Car currentCarData = DataServiceController.User.getCurrentCar();

        this.radius = 10d;
        this.mass = currentCarData.getFinalMaxWeight(); // Gets the car's weight (75 -> 211) (750kg, 2110kg)

        vehicleTractionOnRoad = currentCarData.getFinalOnRoad();// Get traction on a road (.5 -> 15)
        vehicleTractionOffRoad = currentCarData.getFinalOffRoad();// Get traction off a road (.5 -> 15)
        hanlding = currentCarData.getFinalHandling(); // Turning speed (1.5 -> 15)
        baseMaxAccelerationMultiplier = currentCarData.getFinalMaxAccel(); // Maximum acceleration (0.9 -> 18) Acceleration multiplier
        baseMaxSpeed = currentCarData.getFinalMaxSpeed(); // Maximum car top speed (100 -> 1350) km/h
        brakingMultiplier = currentCarData.getBraking(); // Get brakes (2 -> 8)

        this.position = new Vector2(position);
        this.velocity = new Vector2(0, 0);
        this.acceleration = new Vector2(0, 0);

        this.frontAngle = angle;
        this.angularVelocity = 0;

        this.MAX_FUEL = currentCarData.getFinalFuelTankSize(); // Fuel tank size (75 -> 210+250); // This is arbitary
        this.currentFuel = this.MAX_FUEL; // this should be changed such that it has the same gas as the last race

        this.road = road;
        this.furthestTraveledRoad = road.getRoadSegment(0);
        this.currentRoadSegment = road.getClosestRoadToPosition(position);


        centerX = plane.getMaxWidth() / 2;
        centerY = plane.getMaxHeight() / 2;

        this.sprite = racecar_image;


        this.velocityXDebugLine = new Line(centerX, centerY, 0, 0);
        this.velocityYDebugLine = new Line(centerX, centerY, 0, 0);
        this.LookDirectionDebugLine = new Line(centerX, centerY, 0, 0);
        this.velocityXDebugLine.setStroke(Color.RED);
        this.velocityYDebugLine.setStroke(Color.RED);
        this.LookDirectionDebugLine.setStroke(Color.BLUE);
        plane.getChildren().addAll(this.sprite, velocityXDebugLine, velocityYDebugLine, LookDirectionDebugLine);

        this.fuelEffeciency = 1/currentCarData.getFuelEfficiency(); // Get the fuel efficiency (0.7-4) Higher is better economy

    }

    public void update(double deltaTime) {
        updatePhysics(deltaTime); // Do the physics thing

        // Check if the car has reached the next road segment (This is to ensure the car is doing the race in order)
        RoadSegment targetRoad = road.getNextRoadSegment(this.furthestTraveledRoad.getRoad_id());
        if (targetRoad.isPointOnRoad(this.position)) {
            if (this.furthestTraveledRoad != targetRoad) { // A little progress message for debugging
                System.out.println("Car is now at road: " + targetRoad.getRoad_id());
            }
            this.furthestTraveledRoad = targetRoad;
        }

        // Loop through all the road segments and see what road the car is atop of
        this.currentRoadSegment = null;
        for (RoadSegment segment : this.road.getRoadSegments()) {
            if (segment.isPointOnRoad(this.position)) {
                currentRoadSegment = segment;
                roadProgress = currentRoadSegment.getRoad_id();
            }
        }

        if (currentRoadSegment != null) {
            this.currentSurfaceTractionCoeffecient = currentRoadSegment.getMaterial().getTractionCoeffecient();
        } else {
            this.currentSurfaceTractionCoeffecient = Material.OFF_TRACK.getTractionCoeffecient();
        }

        // Update on screen stuff
        this.updateSpriteRotation();
        this.updateDebugLines();
    }


    /**
     * The kinematics for the car
     *
     * @param deltaTime the amount of time stepped since the last update.
     */
    public void updatePhysics(double deltaTime) {
        // Determine the unit vector corresponding to the vehicle's forward heading.
        Vector2 frontUnit = Vector2.fromAngle(frontAngle, 1.0);

        // Compute desired longitudinal acceleration vector from throttle input.
        Vector2 aLongDesired = new Vector2(
                frontUnit.getX() * requestedLongitudinalAccel,
                frontUnit.getY() * requestedLongitudinalAccel
        );

        // Nominal desired acceleration (longitudinal only in current implementation).
        Vector2 aDesired = aLongDesired;

        // Update the gas station attributes
        this.updateGasStationAttributes();

        // Calculate the theoretical maximum acceleration based on material's traction and surface friction.
        double effectiveMaxAccel = calculateEffectiveMaxAccel();

        // If the car is trying to accelerate faster than traction allows, clamp it.
        double desiredMag = aDesired.magnitude();
        if (desiredMag > effectiveMaxAccel) {
            double scale = effectiveMaxAccel / desiredMag;
            acceleration.set(
                    aDesired.getX() * scale,
                    aDesired.getY() * scale
            );
        } else {
            acceleration.set(aDesired);
        }

        // Step velocity by acceleration
        velocity.move(acceleration.getX(), acceleration.getY());

        // Apply air resistance
        velocity.scale(Math.max(1.0 - 0.1 * deltaTime, 0.0));

        // Apply tyre road friction for opposing direction of motion
        velocity.scale(Math.clamp(1-.0065*(1-getDriftCoefficient()),0,1));

        // Align the vector
        alignVelocityToDirection(deltaTime, 0.01);

        // Make sure the car can't go faster than it's rating.
        double ratedMaxSpeed = 10*DataServiceController.User.getCurrentCar().getFinalMaxSpeed();
        if (velocity.magnitude() > ratedMaxSpeed){
            velocity.scale(ratedMaxSpeed/velocity.magnitude());
        }

        // Step the position by velocity
        position.move(
                velocity.getX() * deltaTime,
                velocity.getY() * deltaTime
        );

        // Step the angle by angular velocity
        frontAngle = (frontAngle + angularVelocity * deltaTime) % Math.TAU;
        angularVelocity *= (1 - 1.5 * deltaTime); // Angular drag


        // Reset throttle request and clear temporary acceleration.
        requestedLongitudinalAccel = 0.0;
        acceleration.set(0.0, 0.0);
    }

    public void alignVelocityToDirection(double deltaTime, double maxOmega) {
        double speed = velocity.magnitude();
        if (speed < 1e-6) {
            return; // No significant velocity to align
        }

        // Unit vectors for velocity and direction
        Vector2 V = new Vector2(velocity).scale(1.0 / speed);
        Vector2 D = Vector2.fromAngle(frontAngle, 1.0); // Assuming frontAngle defines the car's facing direction

        // Calculate angle difference and rotation direction
        double dot = V.dot(D);
        double angleDiff = Math.acos(dot); // Angle in [0, pi] radians
        double cross = V.getX() * D.getY() - V.getY() * D.getX();
        double sign = (cross > 0) ? 1 : (cross < 0) ? -1 : 0;

        // Determine rotation rate based on drift coefficient
        double driftCoefficient = getDriftCoefficient();
        double omega = maxOmega * (1 - driftCoefficient); // Higher misalignment -> faster rotation

        // Calculate rotation angle, capped by the actual difference
        double rotationAngle = Math.min(omega * deltaTime, angleDiff) * sign;

        // Rotate velocity and update
        Vector2 newVelocity = Vector2.rotated(velocity, rotationAngle);
        velocity.set(newVelocity);
    }

    private double calculateEffectiveMaxAccel() {
        double maxAccel;
        if (atopGasStation) {
            maxAccel = vehicleTractionOnRoad * Material.ASPHALT.getTractionCoeffecient() * baseMaxAccelerationMultiplier;
        } else if(currentRoadSegment == null) {
            maxAccel = vehicleTractionOffRoad * Material.OFF_TRACK.getTractionCoeffecient() * baseMaxAccelerationMultiplier;
        } else if (!currentRoadSegment.getMaterial().isOffRoad()) {
            maxAccel = vehicleTractionOnRoad * currentSurfaceTractionCoeffecient * baseMaxAccelerationMultiplier;
        } else {
            maxAccel = vehicleTractionOffRoad * currentSurfaceTractionCoeffecient * baseMaxAccelerationMultiplier;
        }

        return maxAccel;
    }


    private void updateSpriteRotation() {
        this.sprite.setRotate(this.frontAngle * 360 / (Math.TAU));
        this.sprite.toFront();
    }


    private void updateDebugLines() {
        double doubleLineLength = 0.5;
        this.velocityXDebugLine.setStartX(centerX);
        this.velocityYDebugLine.setStartX(centerX);
        this.LookDirectionDebugLine.setStartX(centerX);
        this.velocityXDebugLine.setStartY(centerY);
        this.velocityYDebugLine.setStartY(centerY);
        this.LookDirectionDebugLine.setStartY(centerY);
        this.velocityXDebugLine.setEndX(centerX + doubleLineLength * velocity.getX());
        this.velocityYDebugLine.setEndX(centerX);
        this.LookDirectionDebugLine.setEndX(centerX + doubleLineLength * Vector2.fromAngle(frontAngle, doubleLineLength).getX());
        this.velocityXDebugLine.setEndY(centerY);
        this.velocityYDebugLine.setEndY(centerY + doubleLineLength * velocity.getY());
        this.LookDirectionDebugLine.setEndY(centerY + doubleLineLength * Vector2.fromAngle(frontAngle, doubleLineLength).getY());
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

    public void addTurnAngle(double offset) {
        this.angularVelocity += offset;
    }

    public void accelerateForwards(double forceMagnitude) {
        double accelMagnitude = forceMagnitude / mass;
        double fuelDepletion = .0015 * Math.abs(accelMagnitude) * this.fuelEffeciency; // The amount of fuel that will be consumed by this action

        if (this.currentFuel > fuelDepletion) {
            requestedLongitudinalAccel += accelMagnitude;
            this.currentFuel -= fuelDepletion;
        } else if (this.currentFuel > 0) {
            double accRatio = this.currentFuel / fuelDepletion;
            this.currentFuel = 0;
            this.requestedLongitudinalAccel += accelMagnitude * accRatio;
        }
    }

    public void brake(double decelMagnitude) {
        this.velocity.scale(1 / (1 + decelMagnitude * brakingMultiplier * currentSurfaceTractionCoeffecient));
    }


    public double getDriftCoefficient() {
        // Calcualte the drifting coeffecient. (0,1)
        double speed = getSpeed();
        if (speed < 1e-6) {
            return 0;
        }
        Vector2 F = Vector2.fromAngle(frontAngle, 1.0);
        double cross = velocity.dot(F);
        return Math.pow(Math.abs(cross) / speed,4);
    }
    public Vector2 getPosition() {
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
    public boolean doesHaveFuel() {
        return this.currentFuel > 0.1;
    }
    public double getCurrentFuel() {
        return this.currentFuel;
    }
    public double getMAX_FUEL() {
        return this.MAX_FUEL;
    }

    //    public RoadSegment getCurrentRoadSegment(){
//        return this.currentRoadSegment;
//    }
    public boolean isCarOnTrack() {
        return (this.currentRoadSegment != null);
    }
    public boolean isStationary() {
        return (this.velocity.magnitude() < 1);
    }
    public void pumpFuel(double fuelAmount) {
        this.currentFuel = Math.clamp(this.currentFuel + fuelAmount, 0, this.MAX_FUEL);
    }
    /**
     * Check if the car is ontop of a gas station
     *
     * @return Boolean, True if on top, false if elsewhere.
     */
    public boolean isAtopGasStation() {
        return atopGasStation;
    }

    public double getDistanceToGasStation() {
        return distanceToGasStation;
    }

    private void updateGasStationAttributes() {
        atopGasStation = false;
        distanceToGasStation = 99999;
        for (GasStation gasStation : road.getGasStations()) {
            if (gasStation.isPositionOnGasStation(position)) {
                atopGasStation = true;
            }
            double distanceToGas = Vector2.distance(gasStation.getPosition(), position);
            if (distanceToGas < distanceToGasStation) {
                distanceToGasStation = distanceToGas;
            }
        }
    }

    public int getRoadProgress(){
        return roadProgress;
    }
}