// Sphere.java
public class Sphere extends Shape {
    private double radius;

    // Parameterized constructor
    public Sphere(double radius) {
        this.radius = radius;
    }

    // Getter and setter for radius
    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    // Surface area of a sphere: 4 * pi * r^2
    @Override
    public double surface_area() {
        return 4.0 * Math.PI * Math.pow(radius, 2);
    }

    // Volume of a sphere: (4/3) * pi * r^3
    @Override
    public double volume() {
        return (4.0 / 3.0) * Math.PI * Math.pow(radius, 3);
    }

    @Override
    public String toString() {
        return String.format("Sphere (radius = %.2f): Surface Area = %.4f, Volume = %.4f",
                radius, surface_area(), volume());
    }
}
