				// 1
			// 1		1
		// 1		2		1
	// 1		3		3		1
			// (pascal triangle)
import java.util.Scanner;

class pattern{
	public static void main(String args[]){
		int n;
		Scanner sc=new Scanner(System.in);
		
		System.out.print("\nEnter n Number : ");
		n=sc.nextInt();
		
		for(int r=0;r<n;r++){
			for(int s=0;s<n-r;s++)
				System.out.print("  ");
			int a=1;
			for(int c=0;c<=r;c++){
				System.out.print(a+"   ");
				a=a*(r-c)/(c+1);
			}
			System.out.println();
		}
	}
}