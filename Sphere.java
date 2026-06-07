package Shape;

public class Sphere extends Shape {
	private double radius;

	public Sphere(double radius) {
		this.radius = radius;
	}

	public double surface_area() {
		return 4 * Math.PI * radius * radius;
	}
	
	public double volume() {
		return ((4.0)/(3.0)) * Math.PI * Math.pow(radius, 3);
	}
	
	public String toString() {
		return "Sphere surface:" +  surface_area() + "\n" + "Sphere volume:" + volume();
	}
}


