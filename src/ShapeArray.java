// ShapeArray.java
public class ShapeArray {

    public static void main(String[] args) {
        // 1-3. Instantiate one Sphere, one Cylinder, and one Cone
        Shape sphere = new Sphere(5.0);
        Shape cylinder = new Cylinder(3.0, 7.0);
        Shape cone = new Cone(4.0, 6.0);

        // 4. Store the class instances into an array named shapeArray
        Shape[] shapeArray = new Shape[]{sphere, cylinder, cone};

        // 5. Loop through the array and print each object's data using toString()
        for (Shape shape : shapeArray) {
            System.out.println(shape.toString());
        }
    }
}
