/* Write a program in java to create class called fruit (Main class), citrus, sweet and follow below instructions
	a. fruit: take user input like fruitname, fruit price
	b. citrus: take user input citrus fruit name, fruit price
	c. sweet: take user input sweet fruit name, fruit price
	d. All name display properly and use proper method. */
import java.util.Scanner;

class main{
	public static void main(String[] args){
		citrus c=new citrus();
		sweet s=new sweet();
		
		c.getdata();
		s.getdata();
		
		c.putdata();
		s.putdata();
	}
}
class fruit{
	String name;
	double price;
}
class citrus extends fruit{
	public void getdata(){
		Scanner sc=new Scanner(System.in);
		Scanner sc1=new Scanner(System.in);
		
		System.out.println("\n---------------Enter data in Citrus Fruit---------------");
		
		System.out.print("\nEnter Fruit Name : ");
		name=sc1.nextLine();
		
		System.out.print("Enter Fruit Price : ");
		price=sc.nextDouble();
	}
	public void putdata(){
		System.out.println("\n---------------Data of Citrus Fruit---------------");
		
		System.out.println("\nFruit Name : "+name);
		System.out.printf("\nFruit Price : %.2f",price);
	}
}
class sweet extends fruit{
	public void getdata(){
		Scanner sc=new Scanner(System.in);
		Scanner sc1=new Scanner(System.in);
		
		System.out.println("\n---------------Enter data in Sweet Fruit---------------");
		
		System.out.print("\nEnter Fruit Name : ");
		name=sc1.nextLine();
		
		System.out.print("Enter Fruit Price : ");
		price=sc.nextDouble();
	}
	public void putdata(){
		System.out.println("\n---------------Data of Sweet Fruit---------------");
		
		System.out.println("\nFruit Name : "+name);
		System.out.printf("\nFruit Price : %.2f",price);
	}
}