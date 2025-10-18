package volume;

public class calculate{
	public double cubeLength;
	public double cuboidLength,cuboidBreadth,cuboidHeight;
	public double rightCircularCylinderRadius,rightCircularCylinderHeight;
	public double rightCircularConeRadius,rightCircularConeHeight;
	public double sphereRadius;
	public double hemiSphereRadius;
	
	public calculate(double cubeLength,double cuboidLength,double cuboidBreadth,double cuboidHeight,double rightCircularCylinderRadius,double rightCircularCylinderHeight,double rightCircularConeRadius,double rightCircularConeHeight,double sphereRadius,double hemiSphereRadius){
		this.cubeLength = cubeLength;
		
		this.cuboidLength = cuboidLength;
		this.cuboidBreadth = cuboidBreadth;
		this.cuboidHeight = cuboidHeight;
		
		this.rightCircularCylinderRadius = rightCircularCylinderRadius;
		this.rightCircularCylinderHeight = rightCircularCylinderHeight;
		
		this.rightCircularConeRadius = rightCircularConeRadius;
		this.rightCircularConeHeight = rightCircularConeHeight;
		
		this.sphereRadius = sphereRadius;
		
		this.hemiSphereRadius = hemiSphereRadius;
	}
	public double cubeVolume(){
		return cubeLength * cubeLength * cubeLength;
	}
	public double cuboidVolume(){
		return cuboidLength * cuboidBreadth * cuboidHeight;
	}
	public double rightCircularCylinderVolume(){
		return Math.PI * (rightCircularCylinderRadius * rightCircularCylinderRadius) * rightCircularCylinderHeight;
	}
	public double rightCircularConeVolume(){
		return (1.0/3.0) * rightCircularConeRadius * rightCircularConeRadius * rightCircularConeHeight;
	}
	public double sphereVolume(){
		return (4.0/3.0) * Math.PI * sphereRadius * sphereRadius * sphereRadius;
	}
	public double hemiSphereVolume(){
		return (2.0/3.0) * Math.PI * (hemiSphereRadius * hemiSphereRadius * hemiSphereRadius);
	}
}