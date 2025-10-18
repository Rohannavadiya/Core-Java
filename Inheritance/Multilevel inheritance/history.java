import java.util.Scanner;

class main{
	public static void main(String[] args){
		modern m=new modern();
		m.getdata();
	}
}
class history{
	int id;
	String date;
}
class ancient extends history{
	public void ancestors(){
		System.out.println("\nId : "+id);
		System.out.println("Time : "+date);
		System.out.println("Ancestors"); 
	}
}
class modern extends ancient{
	public void getdata(){
		Scanner sc=new Scanner(System.in);
		Scanner sc1=new Scanner(System.in);
		
		System.out.print("\nEnter id : ");
		id=sc.nextInt();
		
		System.out.print("Enter Time : ");
		date=sc1.nextLine();
		
		check();
	}
	public void descendants (){
		System.out.println("\nId : "+id); 
		System.out.println("Time : "+date); 
		System.out.println("Descendants "); 
	}
	public void check(){
		if(date.matches("^\\d+(BC|Bc|bC|bc)$")==true)
			ancestors();
		else if(date.matches("^\\d+(AD|Ad|aD|ad)$")==true)
			descendants();
		else
			System.out.println("\nEnter Valid Time!");
	}
}