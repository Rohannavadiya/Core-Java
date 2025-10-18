// Write a Java program to get user input and check character is vowel or consonant. (hint : char ch=sc.next().charAt(0))
import java.util.Scanner;

class character{
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		
		System.out.print("Enter Characters : ");
		char ch=sc.next().charAt(0);
		
		ch=Character.toLowerCase(ch);
		if(!Character.isLetter(ch))
			System.out.print("Invalid input. Please enter an alphabet character.");
		else{
			if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u')
				System.out.println(ch+" is Vowel.");
			else
				System.out.println(ch+" is Consonant.");
		}
	}
}