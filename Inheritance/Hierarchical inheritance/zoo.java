/* Write a program in java to create three class name zoo (main class), animalsection, birdsection and follow below instructions
	a. Animalsection: take user input enclosureid, enclosurename, animal name
	b. Birdsection: take user input enclosureid, enclosurename, animal name
	c. Display all information using appropriate method */
import java.util.Scanner;

class main{
	public static void main(String[] args){
		animalsection a=new animalsection();
		birdsection b=new birdsection();
		
		a.getdata();
		b.getdata();
		
		a.putdata();
		b.putdata();
	}
}
class zoo{
	int enclosureId;
	String enclosureName,animalName;
}
class animalsection extends zoo{
	public void getdata(){
		Scanner sc=new Scanner(System.in);
		Scanner sc1=new Scanner(System.in);
		
		System.out.println("\n---------------Enter data in Animal Section---------------");
		
		System.out.print("\nEnter Enclosure Id : ");
		enclosureId=sc.nextInt();
		
		System.out.print("Enter Enclosure Name : ");
		enclosureName=sc1.nextLine();
		
		System.out.print("Enter Animal Name : ");
		animalName=sc1.nextLine();
	}
	public void putdata(){
		System.out.println("\n---------------Data of Animal Section---------------");
		
		System.out.println("\nEnclosure Id : "+enclosureId);
		System.out.println("Enclosure Name : "+enclosureName);
		System.out.println("Animal Name : "+animalName);
	}
}
class birdsection extends zoo{
	public void getdata(){
		Scanner sc=new Scanner(System.in);
		Scanner sc1=new Scanner(System.in);
		
		System.out.println("\n---------------Enter data in Bird  Section---------------");
		
		System.out.print("\nEnter Enclosure Id : ");
		enclosureId=sc.nextInt();
		
		System.out.print("Enter Enclosure Name : ");
		enclosureName=sc1.nextLine();
		
		System.out.print("Enter Animal Name : ");
		animalName=sc1.nextLine();
	}
	public void putdata(){
		System.out.println("\n---------------Data of Bird  Section---------------");
		
		System.out.println("\nEnclosure Id : "+enclosureId);
		System.out.println("Enclosure Name : "+enclosureName);
		System.out.println("Animal Name : "+animalName);
	}
}