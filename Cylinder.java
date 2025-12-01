package unit5;

public class Cylinder {
    private int height;
    private static Circle base = new Circle(0, 0, 5);
    private int baseArea;
    public Cylinder(int h, int b) {
        height = h;
        baseArea = b;
    }


    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public double getBase() {
        return baseArea;
    }

    public void setBase(double r) {
        base.setRadius(r);
        baseArea = (int) (Math.PI*base.getRadius()*base.getRadius());
    }

    public void printCylinder() {
        System.out.println("Cylinder with a radius r = " + base.getRadius() + " and height h = " + height);
    }
}
