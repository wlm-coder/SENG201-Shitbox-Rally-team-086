package seng201.team86.RaceSimulation;

import javafx.scene.layout.AnchorPane;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import seng201.team86.Enums.Material;

import java.util.ArrayList;

/**
 * Road manages a list of the RoadSegments and a list of the GasStations for RaceServices.
 * Also has helper methods for getting specific road segments for the RaceCar traction.
 */
public class Road {
    protected final double roadRadius;
    private final AnchorPane plane;

    private final ArrayList<Vector2> nodes;
    private final ArrayList<RoadSegment> roads;
    ArrayList<GasStation> gasStations;

    private final Vector2 finishPosition;
    private final Vector2 startPosition;

    public Road(ArrayList<Vector2> nodes, AnchorPane plane, ArrayList<Material> materials, double roadRadius, ArrayList<GasStation> gasStations){
        if (plane == null) {
            throw new RuntimeException("AnchorPane plane cannot be null!");
        }

        this.plane = plane;
        this.nodes = nodes;
        this.roads = new ArrayList<RoadSegment>(nodes.size()-1);
        this.roadRadius = roadRadius;
        this.gasStations = gasStations;

        for (int i = 0; i < nodes.size() - 1; i++) {
            Vector2 node1 = nodes.get(i);
            Vector2 node2 = nodes.get(i + 1);
            double segmentLength = Vector2.distance(node1, node2);
            Rectangle rect = new Rectangle(0, 0, segmentLength, 2 * roadRadius);
            Circle circle1 = new Circle(node1.getX(), node1.getY(), roadRadius);
            Circle circle2 = new Circle(node2.getX(), node2.getY(), roadRadius);
            plane.getChildren().addAll(rect, circle1, circle2);
            rect.toBack(); circle1.toBack(); circle2.toBack();
            Material roadMaterial = materials.get(i);
            this.roads.add(new RoadSegment(i,node1, node2, roadRadius, roadMaterial, rect, circle1, circle2, plane));
        }
        this.finishPosition = nodes.getLast();
        this.startPosition = nodes.getFirst();
    }

    /**
     * updates the vector locations of all the nodes relative to the car
     * @param cameraLocation
     * @return Road
     */
    public Road updateRoadSegements(Vector2 cameraLocation){
        // Update the sprite location on screen of every road segment (The segment manages the moving of JavaFX shapes)
        for (RoadSegment segment: roads){
            segment.updateSpriteScreenLocation(cameraLocation);
        }

        return this;
    }

    /**
     * Finds the nearest road node relative to the car
     * @param position
     * @return
     */
    public RoadSegment getClosestRoadToPosition(Vector2 position) {
        // Get the closest road to a location by checking the distance to all roads.
        RoadSegment closestSegment = roads.getFirst();
        double closestDistance = closestSegment.getDistanceToCentroid(position);

        for (RoadSegment segment: roads) {
            double testDistance = segment.getDistanceToCentroid(position);
            if (testDistance < closestDistance) {
                closestSegment = segment;
                closestDistance = testDistance;
            }
        }

        return closestSegment;
    }

    public RoadSegment getRoadSegment(int i) {
        return this.roads.get(i);
    }

    /** Get the next road after position i (so i+1) unless i+1 is beyond the number of roads, then just get the last road.
     * */
    public RoadSegment getNextRoadSegment(int i){
        if (i+1< roads.size()){
            return this.roads.get(i+1);
        } else {
            return this.roads.getLast();
        }
    }

    public Vector2 getFinishPosition() {
        return finishPosition;
    }

    public Vector2 getStartPosition(){return startPosition;}

    public Vector2 getSecondPosition(){
        return this.roads.getFirst().pt2;
    }

    public double getRoadRadius(){
        return roadRadius;
    }

    public ArrayList<RoadSegment> getRoadSegments(){
        return this.roads;
    }

    public ArrayList<GasStation> getGasStations() {
        return this.gasStations;
    }


    public int size(){
        return this.roads.size();
    }
}
