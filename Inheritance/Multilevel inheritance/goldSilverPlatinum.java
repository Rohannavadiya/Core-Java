/* Write a program in java to three class name gold, silver, platinum and follow below
instructions:
	a. gold class: take user input gold weight, gold price
	b. silver class: take user input silver weight, silver price 
	c. platinum class: user input platinum weight, platinum price
	d. and display message according to their price like(platinum>gold>silver)  */
import java.util.Scanner;

class main{
	public static void main(String[] args){
		platinum p=new platinum();
		p.getdata();
	}
}
class gold{
	double g_weight,g_price;
}
class silver extends gold{
	double s_weight,s_price;
}
class platinum extends silver{
	double p_weight,p_price;
	
	public void getdata(){
		Scanner sc=new Scanner(System.in);
		
		System.out.print("\nEnter Gold Weight : ");
		g_weight=sc.nextDouble();
		System.out.print("Enter Gold Price : ");
		g_price=sc.nextDouble();
		
		System.out.print("\nEnter Silver Weight : ");
		s_weight=sc.nextDouble();
		System.out.print("Enter Silver Price : ");
		s_price=sc.nextDouble();
		
		System.out.print("\nEnter Platinum Weight : ");
		p_weight=sc.nextDouble();
		System.out.print("Enter Platinum Price : ");
		p_price=sc.nextDouble();
		
		putdata();
	}
	public void putdata(){
		g_price*=g_weight;
		s_price*=s_weight;
		p_price*=p_weight;
		
		if(g_price==s_price&&g_price==p_price)
			System.out.print("\nGold = Silver = Platinum");
		else if(g_price==s_price){
			if(g_price>p_price)
				System.out.print("\nGold = Silver > Platinum");
			else
				System.out.print("\nPlatinum > Gold = Silver");
		}
		else if(s_price==p_price){
			if(s_price>g_price)
				System.out.print("\nSilver = Platinum > Gold");
			else
				System.out.print("\nGold > Silver = Platinum");
		}
		else if(p_price==g_price){
			if(p_price>s_price)
				System.out.print("\nPlatinum = Gold > Silver");
			else
				System.out.print("\nSilver > Platinum = Gold");
		}
		else if(g_price>s_price&&g_price>p_price){
			if(s_price>p_price)
				System.out.print("\nGold > Silver > Platinum");
			else
				System.out.print("\nGold > Platinum > Silver");
		}
		else if(s_price>g_price&&s_price>p_price){
			if(g_price>p_price)
				System.out.print("\nSilver > Gold > Platinum");
			else
				System.out.print("\nSilver > Platinum > Gold");
		}
		else if(p_price>g_price&&p_price>s_price){
			if(g_price>s_price)
				System.out.print("\nPlatinum > Gold > Silver");
			else
				System.out.print("\nPlatinum > Silver > Gold");
		}
	}
}