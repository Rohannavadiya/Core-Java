/* Write a Java program to get input from user and find area of triangle, circle, rectangle using switch case also maintain
	Equilateral triangle formula : (squreroot(3))/4*pow(side,2)
	Rightangle triangle : ½*base*altitude
	All side different : s=(side1+side2+side3) /3            squareroot (s*(s-side1)*(s-side2)*(s-side3))
	Circle = pi*r*r
	Square = s*s (hint : Math.squt,Math.pow)*/
import java.util.Scanner;

class area{
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		
		while(true){
			System.out.println("\n1.Triangle");
			System.out.println("2.Circle");
			System.out.println("3.Rectangle");
			System.out.println("0.Exit");
		
			System.out.print("\n\nEnter your choice : ");
			int ch=sc.nextInt();
		
			switch(ch){
				case 1:
					triangle();
					break;
				case 2:
					circle();
					break;
				case 3:
					rectangle();
					break;
				case 0:
					System.exit(0);
				default:
					System.out.println("\nInvalid choice!");
			}
		}
	}
	static void triangle(){
		Scanner sc=new Scanner(System.in);
		
		while(true){
			System.out.println("\n1.Equilateral Triangle");
			System.out.println("2.Right Angle Triangle");
			System.out.println("3.Scalene Triangle (All sides different)");
			System.out.println("4.Main Menu");
			System.out.println("0.Exit");
		
			System.out.print("\n\nEnter your choice : ");
			int ch=sc.nextInt();
		
			switch(ch){
				case 1:
					System.out.print("\nEnter side : ");
					double side=sc.nextDouble();
					double areaEquilateral=(Math.sqrt(3)/4)*Math.pow(side,2);
					System.out.printf("\nArea of Equilateral : %.2f",areaEquilateral);
					break;
				case 2:
					System.out.print("\nEnter base : ");
					double base=sc.nextDouble();
					System.out.print("Enter altitude : ");
					double altitude=sc.nextDouble();
					double areaRight=0.5*base*altitude;
					System.out.printf("\nArea of Right : %.2f",areaRight);
					break;
				case 3:
					System.out.print("\nEnter Side1 : ");
					double a=sc.nextDouble();
					System.out.print("Enter Side2 : ");
					double b=sc.nextDouble();
					System.out.print("Enter Side3 : ");
					double c=sc.nextDouble();
					double s=(a+b+c)/2;
					double areaScalene=Math.sqrt(s*(s-a)*(s-b)*(s-c));
					System.out.printf("\nArea of Scalene : %.2f",areaScalene);
					break;
				case 4:
					return;
				case 0:
					System.exit(0);
				default:
					System.out.println("\nInvalid choice!");
			}
		}
	}
	static void circle(){
		Scanner sc=new Scanner(System.in);
		
		System.out.print("\nEnter Radius : ");
		double radius=sc.nextDouble();
		double areaCircle=Math.PI*radius*radius;
		System.out.printf("\nArea of Circle : %.2f",areaCircle);
	}
	static void rectangle(){
		Scanner sc=new Scanner(System.in);
		
		while(true){
			System.out.println("\n1.Rectangle");
			System.out.println("2.Square");
			System.out.println("3.Main Menu");
			System.out.println("0.Exit");
		
			System.out.print("\n\nEnter your choice : ");
			int ch=sc.nextInt();
		
			switch(ch){
				case 1:
					System.out.print("\nEnter length : ");
					double length=sc.nextDouble();
					System.out.print("Enter breadth : ");
					double breadth=sc.nextDouble();
					double areaRect=length*breadth;
					System.out.printf("\nArea of Rectangle : %.2f",areaRect);
					break;
				case 2:
					System.out.print("\nEnter side : ");
					double side=sc.nextDouble();
					double areaSquare=Math.pow(side,2);
					System.out.printf("\nArea of Square : %.2f",areaSquare);
					break;
				case 3:
					return;
				case 0:
					System.exit(0);
				default:
					System.out.println("\nInvalid choice!");
			}
		}
	}
}