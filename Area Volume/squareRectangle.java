// Write a program in java to find square and rectangle area using single level inheritance
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Rectangle rect = new Rectangle();
        rect.getdata();
        rect.area();
        rect.volume();
    }
}
class Square {
    double side;

    public void getdata() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter side length of Square: ");
        side = sc.nextDouble();
    }

    public void area() {
        System.out.println("\nArea of Square: " + (side * side));
    }

    public void volume() {
        System.out.println("Volume of Cube: " + (side * side * side));
    }
}
class Rectangle extends Square {
    double length, breadth, height;

    public void getdata() {
        super.getdata();
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter length of Rectangle: ");
        length = sc.nextDouble();
        System.out.print("Enter breadth of Rectangle: ");
        breadth = sc.nextDouble();
        System.out.print("Enter height of Rectangle (for volume): ");
        height = sc.nextDouble();
    }
    public void area() {
        super.area();
        System.out.println("Area of Rectangle: " + (length * breadth));
    }
    public void volume() {
        super.volume();
        System.out.println("Volume of Cuboid: " + (length * breadth * height));
    }
}