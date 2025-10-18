package maths;

public class calculate{
	private int a,b;
	public calculate(int a,int b){
		this.a = a;
		this.b = b;
	}
	public int add(){
		return a + b;
	}
	public int sub(){
		return a - b;
	}
	public int mul(){
		return a * b;
	}
	public double div(){
		if(b!=0)
			return (double) a / b;
		else
			return Double.NaN;
	}
}