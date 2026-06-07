package Shape;

public class Cone extends Shape {
	private double radius;
	private double height;

	public Cone(double radius, double height) {
		this.radius = radius;
		this.height = height;
	}

	public double surface_area() {
		return Math.PI * radius * (radius + Math.sqrt(height * height + radius * radius));
	}
	
	public double volume() {
		return ((1.0)/(3.0)) * Math.PI * radius * radius * height;
	}
	
	public String toString() {
		return "Cone surface:" + surface_area() +"\n" + "Cone volume:" + volume();
	}
}

