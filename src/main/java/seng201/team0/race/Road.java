package seng201.team0.race;

import java.util.ArrayList;

public class Road {
    ArrayList<Vector2> nodes;
    ArrayList<RoadSegment> roads;

    Road(ArrayList<Vector2> nodes){
        this.nodes = nodes;
        this.roads = new ArrayList<RoadSegment>(nodes.size()-1);
        for (int i = 0; i<nodes.size()-1; i++) {
            this.roads.set(i,new RoadSegment(nodes.get(i),nodes.get(i+1), 20, "Asphalt"));
        }
    }
}
