package seng201.team0.race;

public class Vector2 {
    private double x;
    private double y;

    public Vector2(double x, double y) {
        this.x=x;
        this.y=y;
    }
    public Vector2(Vector2 v) {
        this.x=v.getX();
        this.y=v.getY();
    }
    public static Vector2 fromAngle(double theta, double radius){
        return new Vector2(radius*Math.cos(theta),radius*Math.sin(theta));}

    public static double angle(Vector2 position) {
        return Math.atan2(position.getX(),position.getY());
    }

    public double getX() {return this.x;}
    public double getY() {return this.y;}

    public Vector2 move(Vector2 offset){
        this.x = this.x + offset.getX();
        this.y = this.y + offset.getY();
        return this;
    }
    public Vector2 set(Vector2 v){
        this.x = v.getX();
        this.y = v.getY();
        return this;
    }
    public Vector2 setX(double x){
        this.x = x;
        return this;
    }
    public Vector2 setY(double y){
        this.y = y;
        return this;
    }

    public double magnitude(){
        return Math.sqrt(Math.pow(x,2)+Math.pow(y,2));
    }

    public Vector2 sub(Vector2 otherV) {
        this.x -= otherV.getX();
        this.y -= otherV.getY();
        return this;
    }
    public void sub(double x, double y) {
        this.x -= x;
        this.y -= y;
    }
    public Vector2 scale(double scaleFactor){
        this.x *= scaleFactor;
        this.y *= scaleFactor;
        return this;
    }
    public double dot(Vector2 otherV){
        return this.x * otherV.getX() + this.y * otherV.getY();
    }

    public static Vector2 add(Vector2 v1, Vector2 v2) {
        return new Vector2(v1.getX()+v2.getX(),v1.getY()+v2.getY());
    }
    public static Vector2 sub(Vector2 v1, Vector2 v2) {
        return new Vector2(v1.getX()-v2.getX(),v1.getY()-v2.getY());
    }
    public static double distance(Vector2 v1, Vector2 v2) {
        return Vector2.sub(v1,v2).magnitude();
    }
    public static Vector2 average(Vector2 v1, Vector2 v2) {
        return new Vector2(
                (v1.getX()+v2.getX())/2,
                (v1.getY()+v2.getY())/2
        );
    }
    public static Vector2 biassedAverage(Vector2 v1, Vector2 v2, double bias1, double bias2) {
        return new Vector2(
                (v1.getX()*bias1+v2.getX()*bias2)/(bias1+bias2),
                (v1.getY()*bias1+v2.getY()*bias2)/(bias1+bias2)
        );
    }

    public void move(double x, double y) {
        this.x += x;
        this.y += y;
    }

    public Vector2 set(double x, double y) {
        this.x = x;
        this.y = y;
        return this;
    }
}
