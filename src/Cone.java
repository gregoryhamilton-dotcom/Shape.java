public class Cone extends Shape {
    private double radius;
    private double height;

    // Parameterized constructor
    public Cone(double radius, double height) {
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

    // Total surface area of a right circular cone: pi * r * (r + sqrt(r^2 + h^2))
    @Override
    public double surface_area() {
        double slantHeight = Math.hypot(radius, height);
        return Math.PI * radius * (radius + slantHeight);
    }

    // Volume of a right circular cone: (1/3) * pi * r^2 * h
    @Override
    public double volume() {
        return (1.0 / 3.0) * Math.PI * Math.pow(radius, 2) * height;
    }

    @Override
    public String toString() {
        return String.format("Cone (radius = %.2f, height = %.2f): Surface Area = %.4f, Volume = %.4f",
                radius, height, surface_area(), volume());
    }
}
