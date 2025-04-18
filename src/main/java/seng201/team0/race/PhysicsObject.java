package seng201.team0.race;

public abstract class PhysicsObject {
    private float pos_x;
    private float pos_y;
    private float vel_x;
    private float vel_y;
    private float acc_x;
    private float acc_y;

    private float mass;

    protected abstract void step();

    protected void physicsStep(){
        // Upgrade velocity from acceleration
        vel_x += acc_x;
        vel_y += acc_y;
        acc_x = 0;
        acc_y = 0;

        // Update position from velocity
        pos_x += vel_x;
        pos_y += vel_y;
    }

    public PhysicsObject applyForce(float x_force, float y_force){
        acc_x += x_force/this.mass;
        acc_y += y_force/this.mass;
        return this;
    }

    public double distanceToObject(float other_x, float other_y) {
        return Math.sqrt(Math.pow(pos_x-other_x,2f)+Math.pow(pos_y-other_y,2f));
    }
    public double distanceToObject(PhysicsObject otherObject) {
        return distanceToObject(otherObject.pos_x,otherObject.pos_y);
    }

}
