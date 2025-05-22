package seng201.team86.RaceSimulation;

/**
 * An abstract class (for RoadSegment to extend) that helps with point-line-algebra.
 */
public abstract class Line2 {
    protected Vector2 pt1;
    protected Vector2 pt2;
    protected final Vector2 center;


    /**
     * Initilase the Line2 class from a start position and end position
     * @param pt1 The start position of the line
     * @param pt2 The end position of the line
     */
    public Line2(Vector2 pt1, Vector2 pt2){
        this.pt1 = pt1;
        this.pt2 = pt2;
        this.center = Vector2.average(pt1,pt2);
    }

    /**
     * Get a Vector2's distance from the closest point on the line.
     * @param point The point as a Vector2 to get the distance from.
     * @return The distance from the line as a double.
     */
    public double distanceTo(Vector2 point) {
        double numerator = Math.abs((this.pt2.getY() - this.pt1.getY()) * point.getX() -
                (this.pt2.getX() - this.pt1.getX()) * point.getY() +
                this.pt2.getX() * this.pt1.getY() - this.pt2.getY() * this.pt1.getX());
        double denominator = Math.sqrt(Math.pow(this.pt2.getY() - this.pt1.getY(), 2) +
                Math.pow(this.pt2.getX() - this.pt1.getX(), 2));
        return numerator / denominator;
    }

}

