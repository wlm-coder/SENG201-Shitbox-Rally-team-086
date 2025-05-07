package seng201.team0.race;

public class RaceCar {
    //Basic physics
    private final double radius;
    private final double mass;
    private final double traction;
    private Vector2 position;
    private Vector2 velocity;
    private Vector2 acceleration;

    // Drifting
    private double frontAngle;
    private double currentSurfaceFriction = 1.0;
    private double requestedLongitudinalAccel = 0.0;
    private static final double BASE_MAX_ACCEL = 10.0;
    private static final double GRIP_FACTOR = 10.0;

    public RaceCar(double radius, double mass, Vector2 position, double angle, double traction) {
        this.radius = radius;
        this.mass = mass;
        this.traction = traction;
        this.position = new Vector2(position);
        this.velocity = new Vector2(0, 0);
        this.acceleration = new Vector2(0, 0);
        this.frontAngle = angle;
    }

    public double getRadius() {
        return radius;
    }

    public double getX() {
        return position.getX();
    }

    public double getY() {
        return position.getY();
    }

    public double getFrontAngle() {
        return frontAngle;
    }

    public void setFrontAngle(double frontAngle) {
        this.frontAngle = frontAngle % (2 * Math.PI);
    }

    public void addFrontAngle(double offset) {
        this.frontAngle = (frontAngle + offset) % (2 * Math.PI);
    }

    public void setSurfaceFriction(double friction) {
        this.currentSurfaceFriction = friction;
    }

    public void accelerateForwards(double accelMagnitude) {
        requestedLongitudinalAccel = accelMagnitude;
    }

    public void brake(double decelMagnitude) {
        requestedLongitudinalAccel = -decelMagnitude;
    }

    public void update(double deltaTime) {
        Vector2 F = Vector2.fromAngle(frontAngle, 1.0);
        double dot = velocity.getX() * F.getX() + velocity.getY() * F.getY();
        Vector2 V_parallel = new Vector2(F.getX() * dot, F.getY() * dot);
        Vector2 V_perpendicular = Vector2.sub(new Vector2(velocity), V_parallel);
        Vector2 a_long_desired = new Vector2(F.getX() * requestedLongitudinalAccel, F.getY() * requestedLongitudinalAccel);
        Vector2 a_lat_desired = new Vector2(V_perpendicular.getX() * (-GRIP_FACTOR), V_perpendicular.getY() * (-GRIP_FACTOR));
        Vector2 a_desired = Vector2.add(a_long_desired, a_lat_desired);
        double max_accel = traction * currentSurfaceFriction * BASE_MAX_ACCEL;
        double driftCoefficient = getDriftCoefficient();
        double effective_max_accel = max_accel * (1.0 - driftCoefficient * 0.8);
        double a_desired_mag = a_desired.magnitude();
        if (a_desired_mag > effective_max_accel) {
            double scale = effective_max_accel / a_desired_mag;
            acceleration.set(a_desired.getX() * scale, a_desired.getY() * scale);
        } else {
            acceleration.set(a_desired);
        }
        velocity.move(acceleration.getX() * deltaTime, acceleration.getY() * deltaTime);
        position.move(velocity.getX() * deltaTime, velocity.getY() * deltaTime);
        requestedLongitudinalAccel = 0.0;
    }

    public double getDriftCoefficient() {
        double speed = velocity.magnitude();
        if (speed < 1e-6) {
            return 0;
        }
        Vector2 F = Vector2.fromAngle(frontAngle, 1.0);
        double cross = velocity.dot(F);
        return Math.abs(cross) / speed;
    }
}