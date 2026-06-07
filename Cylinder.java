package Shape;

public class Cylinder extends Shape {
	private double radius;
	private double height;

	public Cylinder(double radius, double height) {
		this.radius = radius;
		this.height = height;
	}

	public double surface_area() {
		return (2 * Math.PI * radius * height) + (2 * Math.PI * radius * radius);
	}
	
	public double volume() {
		return Math.PI * radius * radius * height;
	}
	
	public String toString() {
			return "Cylinder surface:" + surface_area() + "\n" + "Cylinder volume:" + volume();
		}
}
