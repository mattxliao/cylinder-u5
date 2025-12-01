package unit5;

public class Circle {
    private int x , y; //origin
    private double radius; //radius

    //default constructor - unit circle
    public Circle() {
        x = 0;
        y = 0;
        radius = 1;
    }

    //general purpose constructor
    public Circle(int a, int b, double r) {
        x = a;
        y = b;
        radius = r;
    }

    public int getY() {return y;}
    public void setY(int y) {this.y = y;}

    public int getX() {return x;}
    public void setX(int x) {this.x = x;}

    public double getRadius() {return radius;}
    public void setRadius(double radius) {this.radius = radius;}

    public boolean isInCircle(int m, int n) {
        return Math.sqrt(Math.pow(m - x, 2) + Math.pow(n - y, 2)) < radius;
    }

    public void translate(int dx, int dy) {
        x += dx;
        y += dy;
    }

    public void tripleTheRadius() {
        radius *= 3;
    }

    public void scale(double factor) {
        radius *= factor;
    }
}
