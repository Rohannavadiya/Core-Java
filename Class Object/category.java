/* Create a class foodproduct and user input product id, product name, product color creates three methods getdata, putdata and 	get category
	getdata(): use for input user data
	putdata() use for print data on screen
	getcategory(): use to show category below by user input of sticker color.
		Sticker		FoodType
		Green			Vegetarian
		Yellow			Contains Egg
		Red			non-vegetarian   */
import java.util.Scanner;

class foodproduct {
	int p_id;
	String p_name,p_color;
	
	public void getdata(){
		Scanner sc=new Scanner(System.in);
		Scanner sc1=new Scanner(System.in);
		
		System.out.print("\nEnter Product id : ");
		p_id=sc.nextInt();
		System.out.print("Enter Product Name : ");
		p_name=sc1.nextLine();
		System.out.print("Enter Product Color : ");
		p_color=sc1.nextLine();
		putdata();
	}
	public void putdata(){
		System.out.println("\nProduct id : "+p_id);
		System.out.println("Product Name : "+p_name);
		System.out.println("Product Color : "+p_color);
		System.out.print("Food Type : ");
		getcategory();
	}
	public void getcategory(){
		if(p_color.equalsIgnoreCase("Green"))
			System.out.print("Vegetarian");
		else if(p_color.equalsIgnoreCase("Yellow"))
			System.out.print("Contains Egg");
		else if(p_color.equalsIgnoreCase("Red"))
			System.out.print("Non-vegetarian");
		else
			System.out.print("-");
	}
	public static void main(String args[]){
		foodproduct f=new foodproduct();
		f.getdata();
	}
}