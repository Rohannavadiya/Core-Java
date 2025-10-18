// Write a program to create package name maths and write first class basicinfo and perform basic mathematical operation on it like (+,-,*,/) and write second file class guant and display all information.
import java.util.Scanner;
import maths.calculate;
import maths.guant;

class basicinfo{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter first number: ");
		int a = sc.nextInt();
		
		System.out.print("Enter second number: ");
		int b = sc.nextInt();
		
		calculate c = new calculate(a,b);
		guant g = new guant();
		g.showResults(c);
	}
}