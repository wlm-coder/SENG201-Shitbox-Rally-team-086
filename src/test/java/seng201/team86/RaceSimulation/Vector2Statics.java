package seng201.team86.RaceSimulation;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class Vector2Statics {

    @Test
    void equalsSame(){
        Vector2 primary = new Vector2(10,10);

        Vector2 same = new Vector2(10,10);
        Vector2 sameButDecimals = new Vector2(10.0,10.0);
        Vector2 sameButFromAnotherVector = new Vector2(new Vector2(10,10));
        Vector2 sameButFromMove = (new Vector2(5,5)).move(5,5);
        assertTrue(Vector2.equals(primary, same));
        assertTrue(Vector2.equals(primary, sameButDecimals));
        assertTrue(Vector2.equals(primary, sameButFromAnotherVector));
        assertTrue(Vector2.equals(primary, sameButFromMove));
    }

    @Test
    void equalsDifferent(){
        Vector2 primary = new Vector2(10,10);

        Vector2 xSame = new Vector2(10,5);
        Vector2 ySame = new Vector2(5,10);
        Vector2 veryDifferent = new Vector2(20,20);
        Vector2 negative = new Vector2(-10,-10);
        Vector2 almostSame = new Vector2(10.0001,10.0001);
        assertFalse(Vector2.equals(primary, xSame));
        assertFalse(Vector2.equals(primary, ySame));
        assertFalse(Vector2.equals(primary, veryDifferent));
        assertFalse(Vector2.equals(primary, negative));
        assertFalse(Vector2.equals(primary, almostSame));
    }

    @Test
    void equalsWithNull() {
        Vector2 primary = new Vector2(10, 10);
        assertFalse(Vector2.equals(primary, null));
        assertFalse(Vector2.equals(null, primary));
        assertTrue(Vector2.equals(null, null));
    }

    @Test
    void equalsWithNaNOrInfinity() {
        Vector2 primary = new Vector2(10, 10);
        Vector2 nanVector = new Vector2(Double.NaN, 10);
        Vector2 infVector = new Vector2(Double.POSITIVE_INFINITY, 10);
        assertFalse(Vector2.equals(primary, nanVector));
        assertFalse(Vector2.equals(primary, infVector));
        assertFalse(Vector2.equals(nanVector, nanVector)); // NaN != NaN
        assertTrue(Vector2.equals(infVector, new Vector2(Double.POSITIVE_INFINITY, 10)));
    }

    @Test
    void add() {
        Vector2 primaryV = new Vector2(1,1);
        Vector2 alpha = new Vector2(1,1);
        Vector2 beta = new Vector2(2,3);
        Vector2 gamma = new Vector2(-2,-2);

        assertTrue(Vector2.equals(new Vector2(2,2), Vector2.add(primaryV,alpha)));

        assertTrue(Vector2.equals(new Vector2(2,2), Vector2.add(primaryV,alpha)));
        assertTrue(Vector2.equals(new Vector2(3,4), Vector2.add(primaryV,beta)));
        assertTrue(Vector2.equals(new Vector2(-1,-1), Vector2.add(primaryV,gamma)));
    }

    @Test
    void sub() {
        Vector2 primaryV = new Vector2(1,1);
        Vector2 alpha = new Vector2(1,1);
        Vector2 beta = new Vector2(2,3);
        Vector2 gamma = new Vector2(-2,-2);

        assertTrue(Vector2.equals(new Vector2(0,0), Vector2.sub(primaryV,alpha)));
        assertTrue(Vector2.equals(new Vector2(-1,-2), Vector2.sub(primaryV,beta)));
        assertTrue(Vector2.equals(new Vector2(3,3), Vector2.sub(primaryV,gamma)));
    }

    @Test
    void distance() {
        Vector2 test1 = new Vector2(9,12);
        assertEquals(15, test1.magnitude());

        Vector2 distanceV = new Vector2(6,8);
        assertEquals(5, Vector2.distance(test1,distanceV));
    }

    @Test
    void average() {
        Vector2 point1 = new Vector2(20,50);
        Vector2 point2 = new Vector2(40, 70);

        assertTrue(Vector2.equals(new Vector2(30,60), Vector2.average(point1,point2)));
    }

    @Test
    void biassedAverage() {
        Vector2 point1 = new Vector2(20,50);
        Vector2 point2 = new Vector2(40, 70);

        double bias1 = 2;
        double bias2 = 6;

        assertTrue(Vector2.equals(new Vector2(35,65), Vector2.biassedAverage(point1,point2,bias1,bias2)));
    }
}