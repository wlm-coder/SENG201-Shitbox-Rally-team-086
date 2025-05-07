package seng201.team0.race;

import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import seng201.team0.gui.RaceController;

import java.util.ArrayList;

public class Road {
    private final double roadRadius;
    private final RaceController raceController;

    ArrayList<Vector2> nodes;
    ArrayList<RoadSegment> roads;

    public Road(ArrayList<Vector2> nodes, RaceController raceController, double roadRadius){
        this.raceController = raceController;
        this.nodes = nodes;
        this.roads = new ArrayList<RoadSegment>(nodes.size()-1);
        this.roadRadius = roadRadius;
        for (int i = 0; i<nodes.size()-1; i++) {
            Vector2 node1 = nodes.get(i);
            Vector2 node2 = nodes.get(i+1);
            Line roadLine = new Line(node1.getX(),node1.getY(),node2.getX(),node2.getY());
            // set the width of roadLine
            Circle circle1 = new Circle(node1.getX(),node1.getY(),roadRadius);
            Circle circle2 = new Circle(node2.getX(),node2.getY(),roadRadius);

            this.roads.set(i,new RoadSegment(node1,node2, 20, "Asphalt",roadLine,circle1,circle2));
        }
    }
}
