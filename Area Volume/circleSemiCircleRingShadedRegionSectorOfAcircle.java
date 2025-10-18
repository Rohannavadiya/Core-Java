// Perform a program in java to find circle, semi-circle, Ring (shaded region), sector of a circle using heretical inheritance
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Circle ===");
        Circle circle = new Circle();
        circle.getdata();
        circle.area();
        circle.volume();

        System.out.println("\n=== Semi-Circle ===");
        SemiCircle semi = new SemiCircle();
        semi.getdata();
        semi.area();
        semi.volume();

        System.out.println("\n=== Ring ===");
        Ring ring = new Ring();
        ring.getdata();
        ring.area();
        ring.volume();

        System.out.println("\n=== Sector ===");
        Sector sector = new Sector();
        sector.getdata();
        sector.area();
        sector.volume();
    }
}
class Circle {
    double radius;
    public void getdata() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter radius: ");
        radius = sc.nextDouble();
    }
    public void area() {
        System.out.println("Area of Circle: " + (Math.PI * radius * radius));
    }
    public void volume() {
        double sphereVolume = (4.0 / 3.0) * Math.PI * Math.pow(radius, 3);
        System.out.println("Volume of Sphere: " + sphereVolume);
    }
}
class SemiCircle extends Circle {
    public void area() {
        System.out.println("Area of Semi-Circle: " + (0.5 * Math.PI * radius * radius));
    }
    public void volume() {
        double hemisphereVolume = (2.0 / 3.0) * Math.PI * Math.pow(radius, 3);
        System.out.println("Volume of Hemisphere: " + hemisphereVolume);
    }
}
class Ring extends Circle {
    double innerRadius;
    public void getdata() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter outer radius: ");
        radius = sc.nextDouble();
        System.out.print("Enter inner radius: ");
        innerRadius = sc.nextDouble();
    }
    public void area() {
        double ringArea = Math.PI * (radius * radius - innerRadius * innerRadius);
        System.out.println("Area of Ring: " + ringArea);
    }
    public void volume() {
        double height = radius; 
        double ringVolume = Math.PI * height * (radius * radius - innerRadius * innerRadius);
        System.out.println("Volume of Hollow Cylinder (Ring): " + ringVolume);
    }
}
class Sector extends Circle {
    double angle;
    public void getdata() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter radius: ");
        radius = sc.nextDouble();
        System.out.print("Enter angle (in degrees): ");
        angle = sc.nextDouble();
    }
    public void area() {
        double sectorArea = (angle / 360.0) * Math.PI * radius * radius;
        System.out.println("Area of Sector: " + sectorArea);
    }
    public void volume() {
        double sectorVolume = (angle / 360.0) * ((4.0 / 3.0) * Math.PI * Math.pow(radius, 3));
        System.out.println("Volume of Spherical Sector: " + sectorVolume);
    }
}