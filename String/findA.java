// Write a program in java to create a string object. Initialize this object with your name. find the length of your name using appropriate string method. find whether the character 'a' is in your name or not if yes find number of times 'a' appears in your name. print location of occurrence of 'a' try same for different string object.
import java.util.Scanner;

class string{
	public static void main(String args[]){
		String n;
		Scanner sc=new Scanner(System.in);
		
		System.out.print("\nEnter String : ");
		n=sc.nextLine();
		
		int count=0;
		for(int i=0;i<n.length();i++){
			if(n.charAt(i)=='a'||n.charAt(i)=='A'){
				count++;
				System.out.println("'A' character on Possion : "+(i+1));
			}
		}
		System.out.println("Total 'A' character in String is : "+count);
	}
}