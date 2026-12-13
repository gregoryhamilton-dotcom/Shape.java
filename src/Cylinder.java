public class Cylinder extends Shape {
    private double radius;
    private double height;

    // Parameterized constructor
    public Cylinder(double radius, double height) {
        this.radius = radius;
        this.height = height;
    }

    // Getters and setters
    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    // Total surface area of a closed cylinder: 2 * pi * r * (r + h)
    @Override
    public double surface_area() {
        return 2.0 * Math.PI * radius * (radius + height);
    }

    // Volume of a cylinder: pi * r^2 * h
    @Override
    public double volume() {
        return Math.PI * Math.pow(radius, 2) * height;
    }

    @Override
    public String toString() {
        return String.format("Cylinder (radius = %.2f, height = %.2f): Surface Area = %.4f, Volume = %.4f",
                radius, height, surface_area(), volume());
    }
}
