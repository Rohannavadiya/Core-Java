package maths;

public class guant {
	public void  showResults(calculate c){
		System.out.println("\nResults:");
		System.out.println("Addition: "+c.add());
		System.out.println("Subtraction: "+c.sub());
		System.out.println("Multiplication: "+c.mul());
		double d = c.div();
		if(Double.isNaN(d))
			System.out.println("Division: not possible (divide by zero)");
		else
			System.out.println("Division: "+d);
	}
}