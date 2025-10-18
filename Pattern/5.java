// A
// B	C
// D	E	F
// G	H	I	J
import java.util.Scanner;

class pattern{
    public static void main(String[] args) {
        char a='A';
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
