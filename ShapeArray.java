package shapeproject;

public class ShapeArray {
    public static void main(String[] args) {
        // Create an array to hold Shape objects (Sphere, Cylinder, Cone)
        Shape[] shapeArray = new Shape[3];

        // Instantiate one Sphere with radius 5 and assign to the array
        shapeArray[0] = new Sphere(5);

        // Instantiate one Cylinder with radius 3 and height 7 and assign to the array
        shapeArray[1] = new Cylinder(3, 7);

        // Instantiate one Cone with radius 4 and height 6 and assign to the array
        shapeArray[2] = new Cone(4, 6);

        // Loop through each Shape object in the array
        for (Shape s : shapeArray) {
            // Print the object's data using its overridden toString() method
            System.out.println(s);
        }
    }
}

