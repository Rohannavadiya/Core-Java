// Write a Java program to find largest and second largest number in array.
import java.util.Scanner;

class largest_smallest{
	public static void main(String args[]){
		int a[]=new int[5];
		Scanner sc=new Scanner(System.in);
		
		System.out.println("\nEnter 5 Element in Array");
		for(int i=0;i<=4;i++){
			System.out.print("Enter "+(i+1)+" Element : ");
			a[i]=sc.nextInt();
		}
		int l=a[0];
		int s=a[0];
		
		for(int i=1;i<=4;i++){
			if(l<a[i])
				l=a[i];
			if(s>a[i])
				s=a[i];
		}
		System.out.print("\nLargest Number : "+l+"\nSmallest Number : "+s);
	}
}