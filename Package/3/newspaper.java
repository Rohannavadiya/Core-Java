/* Write a program to create package news and first class file is newspaper and perform operation like take user input and
	a.	Newspaper name
	b.	Newspaper price
	c.	Newspaper language (English/Gujarati)
And second class like newsinfo and display all data and input taken by user and dynamically perform operation.  */
import java.util.Scanner;
import news.calculate;

class newspaper{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		Scanner sc1 = new Scanner(System.in);
		
		while(true){
			System.out.print("Enter paper name: ");
			String name = sc1.nextLine();
			
			System.out.print("Enter paper price: ");
			double price = sc.nextDouble();
			
			System.out.print("Enter paper language(English/Gujarati): ");
			String language = sc1.nextLine();
			
			String b=language.toLowerCase();
			if(b.equalsIgnoreCase("english")||b.equalsIgnoreCase("gujarati")){
				calculate c = new calculate(name,price,language);
				newsinfo n = new newsinfo();
				n.display(c);
				break;
			}
			else{
				System.out.println("Enter valid language Re-enter whole data!");
			}
		}
		
	}
}
class newsinfo{
	public void display(calculate c){
		System.out.println("\nPaper name: "+c.name);
		System.out.println("Paper price: "+c.price);
		System.out.println("Paper language: "+c.language);
	}
}