// Write a java program that create class bird and Variable like bird name, bird sound, bird fly(yes/no) using method overloading
import java.util.Scanner;

class bird{
	String b_name,b_sound,b_fly;
	public void check(String b_name,String b_sound,String b_fly){
		this.b_name=b_name;
		this.b_sound=b_sound;
		this.b_fly=b_fly;
	}
	public void check(){
		System.out.println("\nBird Name : "+b_name);
		System.out.println("Bird Sound : "+b_sound);
		System.out.println("Bird Fly : "+b_fly);
	}
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		bird b=new bird();
		
		System.out.print("Enter Bird Name : ");
		String b_name=sc.nextLine();
		
		System.out.print("Enter Bird Sound : ");
		String b_sound=sc.nextLine();
		
		System.out.print("Is Bird Fly(Yes/No) : ");
		String b_fly=sc.nextLine();
		
		b.check(b_name,b_sound,b_fly);
		b.check();
	}
}