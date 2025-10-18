// Write a Java program to get user input and print electricity bill
import java.util.Scanner;

class electricity {
	public static void main(String args[]){
		int unit;
		Scanner sc=new Scanner(System.in);
		
		System.out.print("\nEnter Unit : ");
		unit=sc.nextInt();
		
		if(unit>300)
			System.out.print("\nElectricity Bill : "+(unit*8));
		else if(unit>200)
			System.out.print("\nElectricity Bill : "+(unit*5));
		else if(unit>100)
			System.out.print("\nElectricity Bill : "+(unit*5));
		else
			System.out.print("\nEnter 100 Above Units");
		
	}
}