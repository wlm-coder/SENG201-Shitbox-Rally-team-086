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
    void approximatelyEquals(){
        Vector2 primary = new Vector2(10,10);
        Vector2 same = new Vector2(10,10);
        Vector2 sameButDecimals = new Vector2(10.0,10.0);
        Vector2 sameButDecimalsShifted = new Vector2(10.4,9.8);

        assertTrue(Vector2.approximatelyEquals(primary, same));
        assertTrue(Vector2.approximatelyEquals(primary, sameButDecimals));
        assertTrue(Vector2.approximatelyEquals(primary, sameButDecimalsShifted));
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

    @Test
    void angleConversion(){
        Vector2 point1 = new Vector2(10,10);
        double angle = Vector2.angle(point1);
        double magnitude = point1.magnitude();
        Vector2 copyV = Vector2.fromAngle(angle,magnitude);

        assertTrue(Vector2.approximatelyEquals(copyV,point1));
    }

    @Test void rotateByNinetyDegrees(){
        Vector2 point1 = new Vector2(10,10);
        Vector2 rotatedClockwise = new Vector2(10,-10);
        Vector2 rotatedAntiClockwise = new Vector2(-10,10);
        Double point1Angle = Vector2.angle(point1);
        Double point1Magnitude = point1.magnitude();

        Vector2 point1RotatedClockwise = Vector2.rotated(point1, -Math.PI/2);
        Vector2 point2RotatedAntiClockwise = Vector2.rotated(point1, Math.PI/2);

        assertTrue(Vector2.approximatelyEquals(rotatedClockwise, point1RotatedClockwise));
        assertTrue(Vector2.approximatelyEquals(rotatedAntiClockwise, point2RotatedAntiClockwise));
    }

    @Test void rotateByZeroDegrees(){
        Vector2 point1 = new Vector2(10,10);
        Vector2 rotatedByZero = Vector2.rotated(point1, 0);
        assertTrue(Vector2.approximatelyEquals(rotatedByZero, point1));
    }

    @Test void rotatedByOneEightyDegrees(){
        Vector2 point1 = new Vector2(10,10);
        Vector2 rotatedByOneEighty = new Vector2(-10,-10);
        double theta = Math.PI;
        Vector2 rotatedClockwise = Vector2.rotated(point1, theta);
        Vector2 rotatedAntiClockwise = Vector2.rotated(point1, theta);

        assertTrue(Vector2.approximatelyEquals(rotatedClockwise, rotatedByOneEighty));
        assertTrue(Vector2.approximatelyEquals(rotatedAntiClockwise, rotatedByOneEighty));
    }

    @Test void horizontalLookAngle(){
        Vector2 origin = new Vector2(10,0);
        Vector2 target = new Vector2(20,0);

        Double angle = Vector2.lookAngle(origin,target);
        assertEquals(0, angle, 0.001); // 90 Degrees from the positive y-axis
    }
    @Test void negativeHorizontalLookAngle(){
        Vector2 origin = new Vector2(10,0);
        Vector2 target = new Vector2(-10,0);

        Double angle = Vector2.lookAngle(origin,target);
        assertEquals(Math.PI, angle, 0.001); // 90 Degrees from the positive y-axis
    }

    @Test void stepInLookDirection(){
        Vector2 origin = new Vector2(10,0);
        Vector2 target = new Vector2(20,0);
        Double angle = Vector2.lookAngle(origin,target);
        Double distanceBetween = Vector2.distance(origin,target);

        Vector2 steppedInLookDirection = Vector2.add(origin, Vector2.fromAngle(angle,distanceBetween));
        assertTrue(Vector2.approximatelyEquals(steppedInLookDirection,target));

    }
}