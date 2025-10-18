// Perform a program to find area of all triangles using multilevel inheritance (Triangle, right triangle, equilateral triangle, isosceles triangle)
import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        IsoscelesTriangle it = new IsoscelesTriangle();
        it.getdata();
        it.area();
        it.volume();
    }
}
class Triangle {
    double base, height;
    double prismHeight;
    public void getdata() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter base of Triangle: ");
        base = sc.nextDouble();
        System.out.print("Enter height of Triangle: ");
        height = sc.nextDouble();
        System.out.print("Enter prism height (for volume): ");
        prismHeight = sc.nextDouble();
    }
    public void area() {
        System.out.println("\nArea of Triangle: " + (0.5 * base * height));
    }
    public void volume() {
        double vol = (0.5 * base * height) * prismHeight;
        System.out.println("\nVolume of Triangular Prism: " + vol);
    }
}
class RightTriangle extends Triangle {
    public void area() {
        System.out.println("Area of Right Triangle: " + (0.5 * base * height));
    }
    public void volume() {
        double vol = (0.5 * base * height) * prismHeight;
        System.out.println("Volume of Right Triangular Prism: " + vol);
    }
}
class EquilateralTriangle extends RightTriangle {
    double side;
    public void getdata() {
        super.getdata();
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter side of Equilateral Triangle: ");
        side = sc.nextDouble();
    }
    public void area() {
        super.area();
        System.out.println("Area of Equilateral Triangle: " +
            ((Math.sqrt(3) / 4) * side * side));
    }
    public void volume() {
        super.volume();
        double baseArea = (Math.sqrt(3) / 4) * side * side;
        double vol = baseArea * prismHeight;
        System.out.println("Volume of Equilateral Triangular Prism: " + vol);
    }
}
class IsoscelesTriangle extends EquilateralTriangle {
    double equalSide, baseLength;
    public void getdata() {
        super.getdata();
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter equal side length of Isosceles Triangle: ");
        equalSide = sc.nextDouble();
        System.out.print("Enter base length of Isosceles Triangle: ");
        baseLength = sc.nextDouble();
    }
    public void area() {
        super.area();
        double h = Math.sqrt(equalSide * equalSide - (baseLength * baseLength) / 4);
        System.out.println("Area of Isosceles Triangle: " + (0.5 * baseLength * h));
    }
    public void volume() {
        super.volume();
        double h = Math.sqrt(equalSide * equalSide - (baseLength * baseLength) / 4);
        double baseArea = 0.5 * baseLength * h;
        double vol = baseArea * prismHeight;
        System.out.println("Volume of Isosceles Triangular Prism: " + vol);
    }
}