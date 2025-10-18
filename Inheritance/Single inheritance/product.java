/* Write a program in java to one base class and one derived class named costprice(base) and profitprice (derived) follow below instructions:
	a. costprice class take user input: product id, product name, productcost
	b. profitprice class: calculate and display of product profit in derived class  */
import java.util.Scanner;

class main{
	public static void main(String[] args){
		profitprice p=new profitprice();
		p.getdata();
	} 
}
class costprice{
	int id;
	String name;
	double price;
}
class profitprice extends costprice{
	public void getdata(){
		Scanner sc=new Scanner(System.in);
		Scanner sc1=new Scanner(System.in);
		
		System.out.print("\nEnter Product id : ");
		id=sc.nextInt();
		
		System.out.print("Enter Product Name : ");
		name=sc1.nextLine();
		
		System.out.print("Enter Product Price : ");
		price=sc.nextDouble();
		
		putdata();
	}
	public void putdata(){
		System.out.println("\nProduct id : "+id);
		System.out.println("Product Name : "+name);
		System.out.println("Product Price : "+price);
	}
}