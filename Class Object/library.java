/* Write a java program to create class library and variable like book id, book name, book price and print data
		libraryget(): user input for book access
		libraryput(): user data print using this method.  /*
import java.util.Scanner;

class library{
	int b_id;
	String b_name;
	double b_price;
	
	public void libraryget(){
		Scanner sc=new Scanner(System.in);
		Scanner sc1=new Scanner(System.in);
		
		System.out.print("\nEnter Book id : ");
		b_id=sc.nextInt();
		System.out.print("Enter Book Name : ");
		b_name=sc1.nextLine();
		System.out.print("Enter Book Price : ");
		b_price=sc.nextDouble();
		libraryput();
	}
	public void libraryput(){
		System.out.println("\nBook id : "+b_id);
		System.out.println("Book Name : "+b_name);
		System.out.println("Book Price : "+b_price);
	}
	public static void main(String args[]){
		library l=new library();
		l.libraryget();
	}
}