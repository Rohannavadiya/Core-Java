// Write a Java program to sort element of array in ascending  order.
import java.util.Scanner;

class ascending_order{
	public static void main(String args[]){
		int a[]=new int[5];
		Scanner sc=new Scanner(System.in);
		
		System.out.println("\nEnter 5 Element in Array");
		for(int i=0;i<=4;i++){
			System.out.print("Enter "+(i+1)+" Element : ");
			a[i]=sc.nextInt();
		}
		
		for(int i=0;i<=4;i++){
			for(int j=0;j<4;j++){
				if(a[j]>a[j+1]){
					int tmp=a[j];
					a[j]=a[j+1];
					a[j+1]=tmp;
				}
			}
		}
		
		System.out.println("\nArray Ascending order sort");
		for(int i=0;i<=4;i++)
			System.out.println(a[i]);
	} 
}