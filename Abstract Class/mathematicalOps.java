// Write a program in java to perform all basic mathematical operation using abstract class and abstract method
import java.util.Scanner;

class main{
	public static void main(String[] args){
		// math m;
		// option o=new option();
		// m=o;
		math m=new option();
		m.operation();
	}
}
abstract class math{
	double a,b;
	public abstract void operation();
}
class option extends math{
	public void gatdata(){
		Scanner sc=new Scanner(System.in);
		
		System.out.print("\nEnter A : ");
		a=sc.nextDouble();
		
		System.out.print("Enter B : ");
		b=sc.nextDouble();
	}
	public void operation(){
		gatdata();
		
		System.out.printf("\nAddition of "+a+" and "+b+" is %.2f",(a+b));
		System.out.printf("\nSubtraction of "+a+" and "+b+" is %.2f",(a-b));
		System.out.printf("\nMultiplication of "+a+" and "+b+" is %.2f",(a*b));
		System.out.printf("\nDivision of "+a+" and "+b+" is %.2f",(a/b));
	}
}