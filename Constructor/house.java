/* Write a java program that create class called house and get variable like id, house price, house color and parameterize constructor for value of house price and house color.  */
import java.util.Scanner;

class called_house{
	int h_id;
	double h_price;
	String h_color;
	called_house(int id,double price,String color){
		h_id=id;
		h_price=price;
		h_color=color;
	}
	public void putdata(){
		System.out.println("\nHouse id : "+h_id);
		System.out.println("House Price : "+h_price);
		System.out.println("House Color : "+h_color);
	}
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		Scanner sc1=new Scanner(System.in);
		
		System.out.print("\nEnter House id : ");
		int id=sc.nextInt();
		System.out.print("Enter House Price : ");
		double price=sc.nextDouble();
		System.out.print("Enter House Color : ");
		String color=sc1.nextLine();
		
		called_house c_h=new called_house(id,price,color);
		c_h.putdata();
	}
}