// Write a Java program to get user input and find compound interest (ci=p(1+r/100)n-p) (hint : Math.pow()).
import java.util.Scanner;

class compound{
	public static void main(String args[]){
		double ci,p,r,n;
		Scanner sc=new Scanner(System.in);
		
		System.out.print("Enter Principal(initial amount) : ");
		p=sc.nextInt();
		
		System.out.print("Enter Annual interest rste(in percent) : ");
		r=sc.nextInt();
		
		System.out.print("Enter Number of years(term) : ");
		n=sc.nextInt();
		
		ci=p*(Math.pow((1+r/100),n))-p;
		System.out.printf("\n\nCompound Interest : %.2f",ci);
	}
}