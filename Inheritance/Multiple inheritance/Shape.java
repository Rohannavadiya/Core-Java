// Java Program to Implement Shape Interface to calculate area of circle, right-angle triangle, square using interface.
import java.util.Scanner;

class main{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);

        // Circle
        System.out.print("Enter radius of Circle: ");
        double r = sc.nextDouble();
        Circle circle = new Circle(r);

        // Right-Angle Triangle
        System.out.print("Enter base of Right-Angle Triangle: ");
        double b = sc.nextDouble();
        System.out.print("Enter height of Right-Angle Triangle: ");
        double h = sc.nextDouble();
        RightAngleTriangle triangle = new RightAngleTriangle(b, h);

        // Square
        System.out.print("Enter side of Square: ");
        double s = sc.nextDouble();
        Square square = new Square(s);
		
		System.out.println("\n===== Area Results =====");
        circle.ShowArea();
        triangle.ShowArea();
        square.ShowArea();
	}
}
interface Shape{
	public double Area();
}
interface Display{
	public void ShowArea();
}
class Circle implements Shape,Display{
	double radius;
	Circle(double radius){
		this.radius=radius;
	}
	public double Area(){
		return Math.PI * radius * radius;
	}
	public void ShowArea(){
		System.out.printf("Area of Circle: %.2f\n", Area());
	}
}
class RightAngleTriangle implements Shape,Display{
	double base;
    double height;
	RightAngleTriangle(double base,double height){
		this.base=base;
		this.height=height;
	}
	public double Area(){
		return 0.5 * base * height;
	}
	public void ShowArea(){
		System.out.printf("Area of Right-Angle Triangle: %.2f\n", Area());
	}
}
class Square implements Shape,Display{
	double side;
	Square(double side){
		this.side=side;
	}
	public double Area(){
		return side * side;
	}
	public void ShowArea(){
		System.out.printf("Area of Square: %.2f\n", Area());
	}
}