// Write a Java program to input two matrix and calculate matrix multiplication and print on screen.
import java.util.Scanner;

class matrix_multiplication{
	public static void main(String args[]){
		int a[][]=new int[3][3];
		int b[][]=new int[3][3];
		int c[][]=new int[3][3];
		Scanner sc=new Scanner(System.in);
		
		System.out.println("\nEnter First Matrix");
		for(int i=0;i<=2;i++){
			for(int j=0;j<=2;j++){
				System.out.print("Enter on index ["+i+"]["+j+"] : ");
				a[i][j]=sc.nextInt();
			}
		}
		System.out.println("\n\nEnter Second Matrix");
		for(int i=0;i<=2;i++){
			for(int j=0;j<=2;j++){
				System.out.print("Enter on index ["+i+"]["+j+"] : ");
				b[i][j]=sc.nextInt();
			}
		}
		
		for(int i=0;i<=2;i++){
			for(int j=0;j<=2;j++){
				c[i][j]=0;
				for(int k=0;k<=2;k++)
					c[i][j]+=a[i][k]*b[k][j];
			}
		}
		System.out.println("\n\nMatrix Multiplication");
		for(int i=0;i<=2;i++){
			for(int j=0;j<=2;j++)
				System.out.print(c[i][j]+" ");
			System.out.println();
		}
	}
}