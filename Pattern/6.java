/*						*
					*		*
				*		*		*
			*		*		*		*
				*		*		*
					*		*
						*					*/
import java.util.Scanner;

class pattern{
    public static void main(String[] args) {
		int n;
		Scanner sc=new Scanner(System.in);
		
		System.out.print("\nEnter n Number : ");
		n=sc.nextInt();
		
        for(int r=1;r<=n;r++){

            for(int s=r;s<=n;s++){
                System.out.print("  ");
            }
            for(int c=1;c<=r;c++){
                System.out.print("  * ");
            }
            System.out.println();
        }
        for(int r=n-1;r>=1;r--){

            for(int s=r;s<=n;s++){
                System.out.print("  ");
            }
            for(int c=1;c<=r;c++){
                System.out.print("  * ");
            }
            System.out.println();
        }
    }
}