// Write a Java program to user input and print Fibonacci series of number using recursion.
import java.util.Scanner;

class Fibonacci{
	public static int fab(int a){
		if(a==1 || a==0)
			return 1;
		else
			return fab(a-1)+fab(a-2);
	}
	public static void main(String args[]){
		int n;
		Scanner sc=new Scanner(System.in);
		
		System.out.print("\nEnter n Number : ");
		n=sc.nextInt();
		
		System.out.print("Fibonacci : ");
		for(int i=0;i<n;i++)
			System.out.print(fab(i)+" ");
	}
}