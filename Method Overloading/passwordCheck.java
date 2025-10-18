/* Write a java program that create passclass and variable like email, password and check password is valid or not using method overloading.
	password more than 6 character long
	password must contain uppercase lower case and one special character  */
import java.util.Scanner;

class passclass {
	String email,password;
	
	public void check(String email,String password){
		this.email=email;
		this.password=password;
	}
	public void check(){
		boolean valid=password.matches("^(?=\\S{6,8}$)(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[a^-zA-Z0-9]).*$");
		if(valid==true)
			System.out.println("Password is Valid");
		else
			System.out.println("Password is not Valid");
	}
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		passclass p_c=new passclass();
		
		System.out.print("\nEnter Email : ");
		String email=sc.nextLine();
		
		System.out.print("Enter Password : ");
		String password=sc.nextLine();
		
		p_c.check(email,password);
		p_c.check();
	}
}