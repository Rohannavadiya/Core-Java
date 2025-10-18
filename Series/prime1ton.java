// Write a Java program to get user input and print all prime number between 1 to n.
import java.util.Scanner;

class prime {
	public static void main(String args[]){
		int n;
		Scanner sc=new Scanner(System.in);
		
		System.out.print("Enter n Number : ");
		n=sc.nextInt();
		
		System.out.print("\nPrime Number 1 to "+n+" : ");
		for(int i=1;i<=n;i++){
			int flag=0;
			for(int j=1;j<=i;j++){
				if(i%j==0)
					flag++;
			}
			if(flag==2)
				System.out.print(i+" ");
		}
	}
}