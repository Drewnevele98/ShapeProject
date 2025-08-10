package shapeproject;

// Cylinder class inherits from the abstract Shape class
public class Cylinder extends Shape {
    // Attributes to store the radius and height of the cylinder
    private double radius;
    private double height;

    /**
     * Parameterized constructor to initialize radius and height
     * @param radius The radius of the cylinder base
     * @param height The height of the cylinder
     */
    public Cylinder(double radius, double height) {
        this.radius = radius;
        this.height = height;
    }

    /**
     * Calculate the surface area of the cylinder.
     * Formula: 2 * π * r * (r + h)
     * This includes the areas of two circular bases and the side surface
     * @return surface area as a double
     */
    @Override
    public double surface_area() {
        return 2 * Math.PI * radius * (radius + height);
    }

    /**
     * Calculate the volume of the cylinder.
     * Formula: π * r^2 * h
     * @return volume as a double
     */
    @Override
    public double volume() {
        return Math.PI * Math.pow(radius, 2) * height;
    }

    /**
     * Override toString() to provide a formatted string
     * representation of the cylinder's surface area and volume
     * @return String with surface area and volume rounded to 2 decimals
     */
    @Override
    public String toString() {
        return String.format("Cylinder [Surface Area: %.2f, Volume: %.2f]",
                surface_area(), volume());
    }
}
