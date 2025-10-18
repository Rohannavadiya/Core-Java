/* Write a program in java to calculate probability of getting a Heart of queen from 52 deck of card using method overriding use class like
	a. card (main): enter user id, username
	b. probability: check probability toner method
	c. And print all data and also use proper method
	(Hint: probability= possible outcome/total outcome) */
import java.util.Scanner;

class main{
	public static void main(String[] args){
		card c=new probability();
		System.out.printf("Probability of getting Queen of Hearts: %.4f\n",c.calculateProbability());
	}
}
class card{
	int userId;
	String userName;
	public double calculateProbability(){
		return 0.0;
	}
}
class probability extends card{
	public void getdata(){
		Scanner sc=new Scanner(System.in);
		
		System.out.print("Enter User ID: ");
        userId = sc.nextInt();
		sc.nextLine();//consume newline
		System.out.print("Enter Username: ");
        userName = sc.nextLine();
	}
	public double calculateProbability(){
		int possibleOutcome=1;
		int totalOutcome=52;
		
		getdata();
		System.out.println("\n===== Card Probability Report =====");
        System.out.println("User ID   : " + userId);
        System.out.println("Username  : " + userName);
		return (double) possibleOutcome/totalOutcome;
	}
}