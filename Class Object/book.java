/* Write a java program to create class book and user input book id, book name, book price and iso certified use below method to get data and print data
		bookget(): user input for book access
		bookput(): user Data print using this method  */
import java.util.Scanner;

class book{
	int b_id;
	String b_name,b_certified;
	double b_price;
	
	public void bookget(){
		Scanner sc=new Scanner(System.in);
		Scanner sc1=new Scanner(System.in);
		
		System.out.print("\nEnter Book id : ");
		b_id=sc.nextInt();
		System.out.print("Enter Book Name : ");
		b_name=sc1.nextLine();
		System.out.print("Enter Book Price : ");
		b_price=sc.nextDouble();
		System.out.print("Enter Book Certified [Yes/No] : ");
		b_certified=sc1.nextLine();
		bookput();
	}
	public void bookput(){
		System.out.println("\nBook id : "+b_id);
		System.out.println("Book Name : "+b_name);
		System.out.println("Book Price : "+b_price);
		System.out.println("Is Book Certified : "+b_certified);
	}
	public static void main(String args[]){
		book b=new book();
		b.bookget();
	}
}