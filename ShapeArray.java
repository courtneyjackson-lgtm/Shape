package Shape;

public class ShapeArray {

	public static void main(String[] args) {
		
		Shape[] shapeArray = new Shape[3];
		shapeArray[0] = new Sphere(8);
		shapeArray[1] = new Cylinder(4, 6);
		shapeArray[2] = new Cone(3, 5);
		
		for (int i = 0; i < shapeArray.length; i++) {
			System.out.println(shapeArray[i].toString());
		}
	}
}

