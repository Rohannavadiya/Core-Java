	// 1
	// 2 3
	// 4 5 6
	// 7 8 9 10
	// (Floyd triangle)
import java.util.Scanner;

class pattern{
    public static void main(String[] args) {
        int a=1;
		int n;
		Scanner sc=new Scanner(System.in);
		
		System.out.print("\nEnter n Number : ");
		n=sc.nextInt();
		
        for(int r=1;r<=n;r++){
            for(int c=1;c<=r;c++){
                System.out.print(a+++" ");
            }
            System.out.println();
        }
    }
}
