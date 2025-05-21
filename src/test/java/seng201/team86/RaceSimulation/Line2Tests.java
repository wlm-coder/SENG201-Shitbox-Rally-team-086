package seng201.team86.RaceSimulation;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class Line2Tests {
    @Test
    void constructors(){
        new Line2(new Vector2(10,10), new Vector2(20,20));
        new Line2(10,10,20,20);
    }

    @Test
    void onLine(){
        Line2 line = new Line2(20,20,40,40);
        Vector2 point = new Vector2(10,10);

        assertEquals(0,line.distanceTo(point));
    }

    @Test
    void getCenter(){
        Line2 line = new Line2(20,20,40,40);
        Vector2 point = new Vector2(30,30);
        assertTrue(Vector2.equals(point, line.getCenter()));
    }

    @Test
    void nearLine(){
        Line2 line = new Line2(20,20,40,40);
        Vector2 point = new Vector2(40,20);

        double distance = line.distanceTo(point);

        boolean isNear = (distance >= 13) && (distance <= 15); // Should be ~14
        assertTrue(isNear);
    }
}
