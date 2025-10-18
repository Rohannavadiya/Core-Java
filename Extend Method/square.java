/* Java program to find square of any two-digit number using shortcut method and interface
(Hint: (a+b)²=a²+2*(a)*(b)+(b)²) */
import java.util.Scanner;

class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a two-digit number: ");
        int num = sc.nextInt();

        if (num < 10 || num > 99) {
            System.out.println("Please enter a valid two-digit number.");
            return;
        }

        ShortcutSquare obj = new ShortcutSquare();

        System.out.println("Square of " + num + " is: " + obj.calculateSquare(num));
    }
}
interface SquareCalculator {
    int calculateSquare(int num);
}
class NumberBase {
    int a;
    int b;
    public void splitNumber(int num) {
        a = num / 10;
        b = num % 10;
    }
}
class ShortcutSquare extends NumberBase implements SquareCalculator {
    public int calculateSquare(int num) {
        splitNumber(num);
        return (a * a) * 100 + (2 * a * b) * 10 + (b * b);
    }
}