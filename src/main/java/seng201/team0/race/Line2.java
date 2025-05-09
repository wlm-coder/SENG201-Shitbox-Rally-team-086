package seng201.team0.race;

public class Line2 {
    protected Vector2 pt1;
    protected Vector2 pt2;
    protected final Vector2 center;

    public Line2(double x1, double y1, double x2, double y2){
        this.pt1 = new Vector2(x1,y1);
        this.pt2 = new Vector2(x2,y2);
        this.center = Vector2.average(pt1,pt2);
    }

    public Line2(Vector2 pt1, Vector2 pt2){
        this.pt1 = pt1;
        this.pt2 = pt2;
        this.center = Vector2.average(pt1,pt2);
    }

    public double distanceTo(Vector2 point) {
        double numerator = Math.abs((this.pt2.getY() - this.pt1.getY()) * point.getX() -
                (this.pt2.getX() - this.pt1.getX()) * point.getY() +
                this.pt2.getX() * this.pt1.getY() - this.pt2.getY() * this.pt1.getX());
        double denominator = Math.sqrt(Math.pow(this.pt2.getY() - this.pt1.getY(), 2) +
                Math.pow(this.pt2.getX() - this.pt1.getX(), 2));
        return numerator / denominator;
    }

    public Vector2 getCenter() {return center;}

}

