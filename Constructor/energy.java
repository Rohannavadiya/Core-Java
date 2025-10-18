/* Write a java program that create class energy and get variable like k and p and calculate energy using parameterized constructor.
	(hint: k stands for kinetic energy (0.5) *m*(v*v)p stands for potential energy p=m*g*h	 where g=9.8n/kg)  */
import java.util.Scanner;

class Energy{
	double energy,kinetic_energy,potential_energy,mass,velocity,gravity,height;
	Energy(double m,double v,double h){
		mass=m;
		velocity=v;
		height=h;
		gravity=9.8;
	}
	public void calculateEnergy(){
		kinetic_energy=0.5*mass*Math.pow(velocity,2);
		potential_energy=mass*gravity*height;
		energy=kinetic_energy+potential_energy;
		
		System.out.println("\nMass : "+mass+" kg");
		System.out.println("Velocity : "+velocity+" m/s");
		System.out.println("Height : "+height+" m");
		System.out.println("Gravity : "+gravity+" m/s2");
		
		System.out.printf("\nKinetic Energy : %.2f",kinetic_energy);
		System.out.printf("\nPotential Energy : %.2f",potential_energy);
		System.out.printf("\nEnergy : %.2f",energy);
	}
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		
		System.out.print("\nEnter Mass : ");
		double m=sc.nextDouble();
		System.out.print("Enter Velocity : ");
		double v=sc.nextDouble();
		System.out.print("Enter Height : ");
		double h=sc.nextDouble();
		
		Energy e=new Energy(m,v,h);
		e.calculateEnergy();
	}
}