package shapeproject;

public class Cone extends Shape {
    private double radius;  // radius of the base of the cone
    private double height;  // height of the cone

    // Constructor to initialize radius and height
    public Cone(double radius, double height) {
        this.radius = radius;
        this.height = height;
    }

    // Calculate the surface area of the cone
    @Override
    public double surface_area() {
        // Calculate slant height using Pythagorean theorem
        double slantHeight = Math.sqrt(Math.pow(radius, 2) + Math.pow(height, 2));
        // Surface area formula: π * r * (r + slant height)
        return Math.PI * radius * (radius + slantHeight);
    }

    // Calculate the volume of the cone
    @Override
    public double volume() {
        // Volume formula: (1/3) * π * r^2 * h
        return (1.0 / 3.0) * Math.PI * Math.pow(radius, 2) * height;
    }

    // Override toString() to display surface area and volume neatly
    @Override
    public String toString() {
        return String.format("Cone [Surface Area: %.2f, Volume: %.2f]",
                surface_area(), volume());
    }
}

