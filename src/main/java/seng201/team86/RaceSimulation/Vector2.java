package seng201.team86.RaceSimulation;

/**
 * Vector2 is a 2-dimensional vector implementation with many helper methods for algebra.
 */
public class Vector2 {
    private double x;
    private double y;

    /**
     * Initialise a vector from an x and y component as doubles
     * @param x The x component as a double
     * @param y The y component as a double
     */
    public Vector2(double x, double y) {
        this.x=x;
        this.y=y;
    }

    /**
     * Initialise a vector from another vector (By copying teh values and creating a new vector)
     * @param v The vector to clone
     */
    public Vector2(Vector2 v) {
        this(v.getX(),v.getY());
    }

    /**
     * Creates a vector from an angle and magnitude/radius.
     * @param theta The angle (in radians) for the direction component
     * @param radius The radius/magnitude of the vector.
     * @return The vector to return
     */
    public static Vector2 fromAngle(double theta, double radius){
        // This is a static method rather than a constructor due to using two doubles which is already implemented.
        return new Vector2(radius*Math.cos(theta),radius*Math.sin(theta));}

    /**
     * Gets the angle in radians of a vector from the origin.
     * @param position The vector to get the bearing from.
     * @return The angle as a double in radians.
     */
    public static double angle(Vector2 position) {
        return Math.atan2(position.getY(),position.getX());
    }

    public double getX() {return this.x;}
    public double getY() {return this.y;}


    /**
     * Change the x and y component of this vector to another location determined by Vector2 v.
     * @param v The other vector to copy.
     * @return The original vector but moved to the new Vector2 v's location.
     */
    public Vector2 set(Vector2 v){
        this.x = v.getX();
        this.y = v.getY();
        return this;
    }


    /**
     * Get the magnitude of the vector (or it's distance from the origin) through pythagoras's theorem.
     * @return The magnitude of the vector as a double.
     */
    public double magnitude(){
        return Math.sqrt(Math.pow(x,2)+Math.pow(y,2));
    }

    /**
     * Subtract the x and y components of another vector to this vector.
     * @param otherV The other vector to subtract
     * @return The original vector object. But now with subtracted components.
     */
    public Vector2 sub(Vector2 otherV) {
        this.x -= otherV.getX();
        this.y -= otherV.getY();
        return this;
    }


    /**
     * Scale the x,y components of the vector by a scale. I.E (1,2).scale(2) = (2,4)
     * @param scaleFactor The scalar to scale the vector by.
     * @return The original vector object but now with scaled x y components.
     */
    public Vector2 scale(double scaleFactor){
        this.x *= scaleFactor;
        this.y *= scaleFactor;
        return this;
    }

    /**
     * Return the dot product of this vector with another vector.
     * This is commutative.
     * Orthogonal vectors return 0. Parallel vectors returns the product of their magnitudes (Unit vectors: 1).
     * @param otherV The other vector to dot with
     * @return The dot product as a double.
     */
    public double dot(Vector2 otherV){
        return this.x * otherV.getX() + this.y * otherV.getY();
    }

    /**
     * Add the x,y components of 2 vectors and create a new vector2 object with these components.
     * This is commutative.
     * @param v1 The first vector2 for addition.
     * @param v2 The second vector2 for addition.
     * @return The new vector2 object
     */
    public static Vector2 add(Vector2 v1, Vector2 v2) {
        return new Vector2(v1.getX()+v2.getX(),v1.getY()+v2.getY());
    }
    /**
     * Subtract the x,y components of a vector with another vector and create a new vector2 object with these components.
     * This is non-commutative.
     * @param v1 The first vector2 for subtraction.
     * @param v2 The second vector2 for subtraction.
     * @return The new vector2 object
     */
    public static Vector2 sub(Vector2 v1, Vector2 v2) {
        return new Vector2(v1.getX()-v2.getX(),v1.getY()-v2.getY());
    }

    /**
     * Get the distance between two vectors. (The magnitude of the vector's subtracted.)
     * This is commutative.
     * @param v1 The first vector for distancing.
     * @param v2 The second vector for distancing.
     * @return The distance between the two vector's as a double.
     */
    public static double distance(Vector2 v1, Vector2 v2) {
        return Vector2.sub(v1,v2).magnitude();
    }

    /**
     * Get the average (or middle) location of two vectors.
     * This operation is commutative.
     * @param v1 The first vector.
     * @param v2 The second vector.
     * @return The average/middle point of the two vectors as a new Vector2 object.
     */
    public static Vector2 average(Vector2 v1, Vector2 v2) {
        return new Vector2(
                (v1.getX()+v2.getX())/2,
                (v1.getY()+v2.getY())/2
        );
    }

    /**
     * Get the weighted average of two locations/Vector2's.
     * This operation is commutative so long as the biases are switched too.
     * @param v1 The first vector2
     * @param v2 The second vector2
     * @param bias1 How much weight/precedence the first vector2 has/holds.
     * @param bias2 How much weight/precedence the second vector2 has/holds.
     * @return The biased average/middle point of the two vectors. As a new Vector2 object.
     */
    public static Vector2 biassedAverage(Vector2 v1, Vector2 v2, double bias1, double bias2) {
        return new Vector2(
                (v1.getX()*bias1+v2.getX()*bias2)/(bias1+bias2),
                (v1.getY()*bias1+v2.getY()*bias2)/(bias1+bias2)
        );
    }

    /**
     * Move a vector2 by an x component and y component.
     * @param x The x component to move by, as a double
     * @param y The y component to move by, as a double
     * @return The original Vector2 object but now moved by an x and y component.
     */
    public Vector2 move(double x, double y) {
        this.x += x;
        this.y += y;
        return this;
    }

    /**
     * Set a vector2 to a new location by a x component and y component.
     * @param x The new x position. (As a double.)
     * @param y The new y position. (As a double.)
     * @return The original Vector2 object but now at a new location (x,y).
     */
    public Vector2 set(double x, double y) {
        this.x = x;
        this.y = y;
        return this;
    }

    /**
     * Check if the properties of two vectors are equal.
     * @param v1 The first vector to compare.
     * @param v2 The second vector to compare.
     * @return A boolean: True of the x and y components are the same and False if they are not the same.
     */
    public static boolean equals(Vector2 v1, Vector2 v2){
        if (v1 == null && v2 == null) return true;
        if (v1 == null || v2 == null) return false;
        return ((v1.getX()==v2.getX()) && (v1.getY()==v2.getY()));
    }

    /**
     * Create a new vector that is x rounded and y rounded.
     * @param v The vector to get the x and y component from.
     * @return A new object with attributes that are the rounded version of the other vectors.
     */
    public static Vector2 round(Vector2 v){
        return new Vector2(Math.round(v.getX()),Math.round(v.getY()));
    }

    /**
     * Check if two vectors rounded are equal.
     * @param v1 The first vector to compare
     * @param v2 The second vector to compare
     * @return True if the rounded versions of the vectors are the same. False if they are not.
     */
    public static boolean approximatelyEquals(Vector2 v1, Vector2 v2){
        if (v1 == null && v2 == null) return true;
        if (v1 == null || v2 == null) return false;
        return equals(round(v1), round(v2));
    }

    /**
     * Create a copy object of the original vector but rotated theta radians.
     * @param v The original vector to copy
     * @param theta How much the vector should be rotated in radians.
     * @return
     */
    public static Vector2 rotated(Vector2 v, double theta){
        double angle = Vector2.angle(v);
        double magnitude = v.magnitude();
        return Vector2.fromAngle(angle+theta, magnitude);
    }

    /**
     * Get a bearing (in radians) from one location to another.
     * @param position The origin to take the bearing form.
     * @param lookingAt The location to take the bearing towards.
     * @return The bearing (in radians)
     */
    public static Double lookAngle(Vector2 position, Vector2 lookingAt){
        return Vector2.angle(Vector2.sub(lookingAt,position));
    }

    /**
     * Find the middle point between two vectors. With a parameter t
     * NOTE - This is different to a weighted average as it only has one parameter for finding a middle point.
     * @param v1 The origin/location to start from.
     * @param v2 The end/location to move toward as t goes to 1
     * @param t Value  (0-1) that influences the location of the middle point. t=0 => v1, t=1 => v2 t=.5 => Center
     * @return The location in between v1 and v2 as a factor of t.
     */
    public static Vector2 interpolate(Vector2 v1, Vector2 v2, double t) {
        return new Vector2(
                v1.getX() + t * (v2.getX() - v1.getX()),
                v1.getY() + t * (v2.getY() - v1.getY())
        );
    }

    /**
     * Get a unit vector version of the vector.
     * Get a copy of the vector, but length = 1.
     * @param v The vector to base the direction from
     * @return The unit vector.
     */
    public static Vector2 unitVector(Vector2 v){
        return new Vector2(v.getX()/v.magnitude(),v.getY()/v.magnitude());
    }

}
