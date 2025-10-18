// Write a Java program to get user input number and check number is prime or not.
import java.util.Scanner;

class prime {
	public static void main(String args[]){
		int n;
		Scanner sc=new Scanner(System.in);
		
		System.out.print("Enter a Number : ");
		n=sc.nextInt();
		
		int flag=0;
		for(int i=1;i<=n;i++){
			if(n%i==0)
				flag++;
		}
		if(flag==2)
			System.out.print("\nNumber is prime");
		else
			System.out.print("\nNumber is not prime");
	}
}