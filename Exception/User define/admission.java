// Write a java program to create user defined exception input student name, 5 subjects marks and total, percentage if a percentage < 90 and admission not allow and percentage >= 90 admission allow(dynamic input and display data if valid otherwise show exception message). 
import java.util.Scanner;

class AdmissionException extends Exception {
	public AdmissionException (String message){
		super(message);
	}
}
class InvalidMarksException extends Exception{
	public InvalidMarksException (String message){
		super(message);
	}
}
class admission {
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		
		try{
			System.out.print("Enter Name: ");
			String name = sc.nextLine();
			
			int total = 0;
			int[] arr = new int[5];
			System.out.println("\nEnter 5 Subject marks");
			for(int i=0;i<=4;i++){
				System.out.print("Enter Subject "+(i+1)+" Marks: ");
				arr[i] = sc.nextInt();
				total+=arr[i];
				if(arr[i] < 39 || arr[i] > 101)
					throw new InvalidMarksException("Marks should be between 40 and 100!");
			}
			double per=(double) total/5.0;
			
			if(per < 90)
				throw new AdmissionException("Admission Not Allowed! Percentage = " + per);
			else{
				System.out.println("\nName: "+name);
				for(int i=0;i<=4;i++)
					System.out.println("Subject "+(i+1)+" Marks: "+arr[i]);
				System.out.println("Total Marks: " + total);
				System.out.println("Percentage: "+per);
				System.out.println("Admission Allowed!");
			}
		} catch(AdmissionException | InvalidMarksException e){
			System.out.print(e.getMessage());
		}
		
	}
}