// Write a Java program to get user input and print factorial of number using recursion.
import java.util.Scanner;

class factorial{
	static int fact(int n){
		if(n==1)
			return 1;
		else
			return n*fact(n-1);
	}
	public static void main(String args[]){
		int n;
		Scanner sc=new Scanner(System.in);
		
		System.out.print("Enter n Number : ");
		n=sc.nextInt();
		
		System.out.print("Factorial : "+fact(n));
	}
}