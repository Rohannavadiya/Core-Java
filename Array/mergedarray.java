// Write a Java program to get two array input by nomically and merge two array and print merged array.
import java.util.Scanner;

class merge{
	public static void main(String args[]){
		int f,s;
		Scanner sc=new Scanner(System.in);
		
		System.out.print("\nEnter First Array size : ");
		f=sc.nextInt();
		
		System.out.print("Enter Second Array size : ");
		s=sc.nextInt();
		
		int a[]=new int[f];
		int b[]=new int[s];
		int c[]=new int[f+s];
		int k=0;
		
		System.out.println("\nEnter "+f+" Element in First Array\n");
		for(int i=0;i<f;i++){
			System.out.print("Enter "+(i+1)+" Element : ");
			a[i]=sc.nextInt();
			c[k++]=a[i];
		}
		
		System.out.println("\nEnter "+s+" Element in Second Array\n");
		for(int i=0;i<s;i++){
			System.out.print("Enter "+(i+1)+" Element : ");
			b[i]=sc.nextInt();
			c[k++]=b[i];
		}
		
		System.out.println("\nMerge Two Array\n");
		for(int i=0;i<f+s;i++)
			System.out.println(c[i]);
	}
}