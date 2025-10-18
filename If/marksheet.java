import java.util.Scanner;

class mark{
    public static void main(String args[]) {
        int a[]=new int[5],t=0;
		float p;
        Scanner sc=new Scanner(System.in);

        System.out.print("Enter 5 Subject mark \n\n");

        for(int i=0;i<=4;i++){
            System.out.print("Enter "+(i+1)+" Subject Mark : ");
            a[i]=sc.nextInt();
			t+=a[i];
        }
		System.out.println("\nTotal : "+t);
		p=(float)t/5;
		
		if(!(p>39)){
			System.out.println("Percentage : -");
			System.out.println("Result : Fail");
		}
		else{
			System.out.println("Percentage : "+p);
			if(p>80)
				System.out.println("Grade : A");
			else if(p>70)
				System.out.println("Grade : B");
			else if(p>50)
				System.out.println("Grade : C");
			else
				System.out.println("Grade : D");
		}
    }
}