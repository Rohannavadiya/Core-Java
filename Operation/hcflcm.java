// Write a Java program to get input from user and print hcf and lcm of two number.
import java.util.Scanner;

class lcm_hcf{
	public static void main(String args[]){
		int num1,num2;
		Scanner sc=new Scanner(System.in);
		
		System.out.print("Enter Number 1 : ");
		num1=sc.nextInt();
		
		System.out.print("Enter Number 2 : ");
		num2=sc.nextInt();
		
		int a=num1;
		int b=num2;
		
		while(b!=0){
			int tmp=b;
			b=a%b;
			a=tmp;
		}
		int hcf=a;
		
		int lcm=(num1*num2)/hcf;
		
		System.out.println("\nLCM of "+num1+" and "+num2+" : "+lcm);
		System.out.println("HCF of "+num1+" and "+num2+" : "+hcf);
	}
}