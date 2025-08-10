package shapeproject;

// Sphere class inherits from the abstract Shape class
public class Sphere extends Shape {
    // Attribute to store the radius of the sphere
    private double radius;

    /**
     * Parameterized constructor to initialize the radius
     * @param radius The radius of the sphere
     */
    public Sphere(double radius) {
        this.radius = radius;
    }

    /**
     * Calculate the surface area of the sphere.
     * Formula: 4 * π * r^2
     * @return surface area as a double
     */
    @Override
    public double surface_area() {
        return 4 * Math.PI * Math.pow(radius, 2);
    }

    /**
     * Calculate the volume of the sphere.
     * Formula: (4/3) * π * r^3
     * @return volume as a double
     */
    @Override
    public double volume() {
        return (4.0 / 3.0) * Math.PI * Math.pow(radius, 3);
    }

    /**
     * Override toString() to provide a formatted string
     * representation of the sphere's surface area and volume
     * @return String with surface area and volume rounded to 2 decimals
     */
    @Override
    public String toString() {
        return String.format("Sphere [Surface Area: %.2f, Volume: %.2f]",
                surface_area(), volume());
    }
}

