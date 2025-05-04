package seng201.team0.race;

public class RoadSegment extends Line2{
    final double radius;
    final double nodeLength;
    final String material;

    public RoadSegment(Vector2 pt1, Vector2 pt2, double radius, String material) {
        super(pt1, pt2);
        this.radius = radius;
        this.material = material;
        this.nodeLength = Vector2.distance(pt1,pt2);
    }

    public boolean isPointOnRoad(Vector2 location){
        double d1 = Vector2.distance(super.pt1, location);
        double d2 = Vector2.distance(super.pt2, location);
        double dl = super.distanceTo(location);

        boolean isOnCircle1 = (d1 <= radius);
        boolean isOnCircle2 = (d2 <= radius);
        boolean isNearLine = (dl <= radius);
        boolean isOnLargeCircle1 = (d1 <= nodeLength);
        boolean isOnLargeCircle2 = (d2 <= nodeLength);

        return (isOnCircle1 || isOnCircle2 ||
                (isNearLine && isOnLargeCircle1&&isOnLargeCircle2));
    }
    public double getDistanceToCentriod(Vector2 location){
        return Vector2.distance(location,super.center);
    }
}
