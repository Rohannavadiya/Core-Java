/* Write a program to create package name convert and first class computer and perform operation like
	a.	Meter to centimeter (1m=100cm)
	b.	Fahrenheit to Celsius (c=(f-32)/1.8)
	c.	Rim to paper (1rim=500paper)
And second class like cmain and display all data and input taken by user and dynamically perform operation.  */
import java.util.Scanner;
import convert.calculate;

class computer{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter value in meter: ");
		double meter = sc.nextDouble();
	
		System.out.print("Enter value in fahrenheit: ");
		double fahrenheit = sc.nextDouble();
		
		System.out.print("Enter value in rim: ");
		double rim = sc.nextDouble();
	
		calculate c = new calculate(meter,fahrenheit,rim);
		c.toConvert();
		
		cmain obj = new cmain();
		obj.display(c);
	}
}
class cmain{
	public void display(calculate c){
		System.out.println("\nMeter: "+c.meter+"m to Centimeter: "+c.centimeter+"cm");
		System.out.println("Fahrenheit: "+c.fahrenheit+"°F to Celsius: "+c.celsius+"°C");
		System.out.println("Rim: "+c.rim+" to Paper: "+c.paper);
	}
}