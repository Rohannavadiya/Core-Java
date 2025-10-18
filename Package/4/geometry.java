/* Write a program to create package volume and first-class file is geometry and take user input dynamically and perform operation.
	a.	Cube volume
	b.	Cuboid volume
	c.	Right circular cylinder volume
	d.	Right circular cone volume
	e.	Sphere volume
	f.	Hemi sphere volume
And second class like display volume and display all data  */
import java.util.Scanner;
import volume.calculate;

class geometry{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		
		System.out.print("==== Input for Cube volume ====\nEnter side length: ");
		double cubeLength = sc.nextDouble();
		
		System.out.print("\n==== Input for Cuboid Volume ====\nEnter length: ");
		double cuboidLength = sc.nextDouble();
		System.out.print("Enter breadth(width): ");
		double cuboidBreadth = sc.nextDouble();
		System.out.print("Enter height: ");
		double cuboidHeight = sc.nextDouble();
		
		System.out.print("\n==== Input for Right Circular Cylinder Volume ====\nEnter radius: ");
		double rightCircularCylinderRadius = sc.nextDouble();
		System.out.print("Enter height: ");
		double rightCircularCylinderHeight = sc.nextDouble();
		
		System.out.print("\n==== Input for Right Circular Cone Volume ====\nEnter radius: ");
		double rightCircularConeRadius = sc.nextDouble();
		System.out.print("Enter height: ");
		double rightCircularConeHeight = sc.nextDouble();
		
		System.out.print("\n==== Input for Sphere Volume ====\nEnter radius: ");
		double sphereRadius = sc.nextDouble();
		
		System.out.print("\n==== Input for Hemisphere Volume ====\nEnter radius: ");
		double hemiSphereRadius = sc.nextDouble();
		
		calculate c = new calculate(cubeLength,cuboidLength,cuboidBreadth,cuboidHeight,rightCircularCylinderRadius,rightCircularCylinderHeight,rightCircularConeRadius,rightCircularConeHeight,sphereRadius,hemiSphereRadius);
		
		displayVolume d = new displayVolume();
		d.display(c);
	}
}
class displayVolume{
	public void display(calculate c){
		System.out.println("\nCube Volume: "+c.cubeVolume());
		System.out.println("Cuboid Volume: "+c.cuboidVolume());
		System.out.println("Right Circular Cylinder Volume: "+c.rightCircularCylinderVolume());
		System.out.println("Right Circular Cone Volume: "+c.rightCircularConeVolume());
		System.out.println("Sphere Volume: "+c.sphereVolume());
		System.out.println("Hemi Sphere Volume: "+c.hemiSphereVolume());
	}
}