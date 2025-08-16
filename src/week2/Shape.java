//Name:Yi-Chun,Lien
//Course Number:ITC-5102
//Student Number:n01745009
package week2;
public class Shape {
	protected double area;
	public Shape() {
		this.area=0;
	}
	public void calculateArea() {
		System.out.println("Area calculation not implemented.");
	}
	public double getArea() {
		return area;
	}
}
 class Circle extends Shape{
	private double radius;
	public Circle(double radius) {
		super();
		this.radius=radius;
		calculateArea();
	}
	@Override
	public void calculateArea() {
		area=Math.PI * radius * radius;
	}
}
 class Rectangle extends Shape{
	 private double len;
	 private double wid;
	 public Rectangle(double len, double wid) {
		 super();
		 this.len=len;
		 this.wid=wid;
		 calculateArea();
	 }
	 @Override
	 public void calculateArea() {
		 area=len * wid;
	 }
 }