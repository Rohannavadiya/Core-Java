package convert;

public class calculate{
	public double meter,fahrenheit,rim;
	public double centimeter,celsius,paper;
	
	public calculate(double meter,double fahrenheit,double rim){
		this.meter = meter;
		this.fahrenheit = fahrenheit;
		this.rim = rim;
	}
	public void toConvert(){
		centimeter = meter * 100;
		celsius = (fahrenheit-32) / 1.8;
		paper = rim * 500;
	}
}