// Perform program to find parallelogram, Rhombus, Trapezium Area use multilevel inheritance.
import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Trapezium tp = new Trapezium();
        tp.getdata();
        tp.area();
        tp.volume();
    }
}
class Parallelogram {
    double base, height;
    double prismHeight;

    public void getdata() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter base of Parallelogram: ");
        base = sc.nextDouble();
        System.out.print("Enter height of Parallelogram: ");
        height = sc.nextDouble();
        System.out.print("Enter prism height (for volume): ");
        prismHeight = sc.nextDouble();
    }
    public void area() {
        System.out.println("\nArea of Parallelogram: " + (base * height));
    }
    public void volume() {
        double vol = (base * height) * prismHeight;
        System.out.println("\nVolume of Parallelogram Prism: " + vol);
    }
}
class Rhombus extends Parallelogram {
    double d1, d2;
    public void getdata() {
        super.getdata();
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first diagonal of Rhombus: ");
        d1 = sc.nextDouble();
        System.out.print("Enter second diagonal of Rhombus: ");
        d2 = sc.nextDouble();
    }
    public void area() {
        super.area();
        System.out.println("Area of Rhombus: " + (0.5 * d1 * d2));
    }
    public void volume() {
        super.volume();
        double baseArea = 0.5 * d1 * d2;
        double vol = baseArea * prismHeight;
        System.out.println("Volume of Rhombus Prism: " + vol);
    }
}
class Trapezium extends Rhombus {
    double a, b, trapHeight;
    public void getdata() {
        super.getdata();
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first parallel side of Trapezium: ");
        a = sc.nextDouble();
        System.out.print("Enter second parallel side of Trapezium: ");
        b = sc.nextDouble();
        System.out.print("Enter height of Trapezium: ");
        trapHeight = sc.nextDouble();
    }
    public void area() {
        super.area();
        System.out.println("Area of Trapezium: " + ((a + b) / 2 * trapHeight));
    }
    public void volume() {
        super.volume();
        double baseArea = ((a + b) / 2) * trapHeight;
        double vol = baseArea * prismHeight;
        System.out.println("Volume of Trapezium Prism: " + vol);
    }
}