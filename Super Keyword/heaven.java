/* Write a program to create three class called heaven(main), God, angel and follow below instructions
	a. Heaven class: take user input for take door number to God like 1 and 2
	b. God: take user input for take user input like godgate
	c. Angel: take user input for take user input like angelgate
	d. Display all data in proper format and use of suer keyword and method */
import java.util.Scanner;

class main{
	public static void main(String[] args){
		angel a=new angel();
		a.getdata();
	}
}
class heaven{
	int n;
}
class god extends heaven{
	public void putdata(){
		System.out.println("\nUser input : "+n);
		System.out.println("Godgate");
	}
}
class angel extends god{
	public void getdata(){
		Scanner sc=new Scanner(System.in);
		
		System.out.print("\nEnter a Number : ");
		n=sc.nextInt();
		
		check();
	}
	public void check(){
		if(n==1)
			super.putdata();
		else if(n==2)
			putdata();
		else
			System.out.println("\nInvalid input!");
	}
	public void putdata(){
		System.out.println("\nUser input : "+n);
		System.out.println("Angelgate");
	}
}