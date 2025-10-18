/*			1
		2	3	2
	3	4	5	4	3
4	5	6	7	6	5	4		*/
import java.util.Scanner;

class pattern{
	public static void main(String args[]){
		int a=0;
		int n;
		Scanner sc=new Scanner(System.in);
		
		System.out.print("\nEnter n Number : ");
		n=sc.nextInt();
		
		for(int r=1;r<=n;r++){
			for(int s=r;s<=n;s++)
				System.out.print("  ");
			for(int c=1;c<=r;c++)
				System.out.print(++a+" ");
			for(int c=2;c<=r;c++)
				System.out.print(--a+" ");
			System.out.println();
		}
	}
}