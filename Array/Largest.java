import java.util.Scanner;

class l_sl{
	public static void main(String args[]){
		int a[]=new int[5];
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter 5 Element");
		for(int i=0;i<=4;i++){
			System.out.print("Enter Element on index ["+(i+1)+"] : ");
			a[i]=sc.nextInt();
		}
		
		for(int i=0;i<=4;i++){
			for(int j=0;j<4;j++){
				if(a[j]<a[j+1]){
					int tmp=a[j];
					a[j]=a[j+1];
					a[j+1]=tmp;
				}
			}
		}
		int sl=0;
		int chack=0;
		for(int i=0;i<4;i++){
			if(a[i]>a[i+1]){
				sl=a[i+1];
				chack=1;
				break;
			}
		}
		if(chack==1){
			System.out.println("\nLargest Element : "+a[0]); 
			System.out.println("Second Largest Element : "+sl); 
		}
		else{
			System.out.println("\nLargest Element : "+a[0]); 
			System.out.println("Not found any second largest element"); 
		}
	}
}