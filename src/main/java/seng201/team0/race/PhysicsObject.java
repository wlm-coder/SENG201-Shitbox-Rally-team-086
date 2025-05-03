package seng201.team0.race;

public abstract class PhysicsObject {
    private final double radius;
    private final double mass;
    private Vector2 position;
    private Vector2 velocity;
    private double frontAngle;

    public PhysicsObject(double radius, double mass,double x,double y) {
        this.radius = radius;
        this.mass = mass;
        this.position = new Vector2(x,y);
        this.velocity = new Vector2(0,0);
        this.frontAngle = 0;
    }
    public PhysicsObject(double radius, double mass,double x,double y, double angle) {
        this.radius = radius;
        this.mass = mass;
        this.position = new Vector2(x,y);
        this.velocity = new Vector2(0,0);
        this.frontAngle = angle;
    }

    public double getRadius(){
        return radius;
    }
    public double getX(){
        return position.getX();
    }
    public double getY(){
        return position.getY();
    }

    public void applyForce(double fx, double fy){
        double ax = fx/mass;
        double ay = fy/mass;
        velocity.move(ax,ay);
    }

    public PhysicsObject stepVelocity(double deltaTime){
        position.move(
                velocity.getX()*deltaTime,
                velocity.getY()*deltaTime
        );
        return this;
    }

    public PhysicsObject applyFriction(double coefficient, double deltaTime){
        this.velocity.sub(
                this.velocity.getX()*coefficient*deltaTime,
                this.velocity.getY()*coefficient*deltaTime
        );
        return this;
    }
    public static double getEdgeDistanceBetweenBodies(PhysicsObject body1, PhysicsObject body2){
        return getCOMDistanceBetweenBodies(body1,body2) - body1.getRadius() - body2.getRadius();
    }
    public static double getCOMDistanceBetweenBodies(PhysicsObject body1, PhysicsObject body2){
        return Vector2.distance(body1.position,body2.position);
    }
    public Boolean doesCircleIntersectLine(Vector2 center, double cRadius) {
        throw new RuntimeException("Not implemented!");
    }
    public double distanceToLine(Line2 l) {
        return l.distanceTo(this.position);
    }

    public double getFrontAngle() {
        return frontAngle;
    }

    public void setFrontAngle(double frontAngle) {
        this.frontAngle = frontAngle%Math.TAU;
    }

    public void addFrontAngle(double offset) {
        this.frontAngle = (frontAngle+offset)%Math.TAU;
    }
}
