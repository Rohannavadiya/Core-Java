/* write a program to create interface country, India, Japan, village and print message like Country base interface
	India extends or implements from country
	Japan extends or implements from country
	Village extends or implements from India, Japan
	Show message by user input: India: country of God, Japan: country of paradise, village: village of God and paradise */
import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your choice (India/Japan/Village): ");
        String choice = sc.nextLine();

        Place place = new Place(choice);
        place.showMessage();
    }
}
interface Country {
    void showMessage();
}
interface India extends Country {
}
interface Japan extends Country {
}
interface Village extends India, Japan {
}
class Place implements Village {
    String choice;
    public Place(String choice) {
        this.choice = choice;
    }
    public void showMessage() {
        switch (choice.toLowerCase()) {
            case "india":
                System.out.println("India: country of God");
                break;
            case "japan":
                System.out.println("Japan: country of paradise");
                break;
            case "village":
                System.out.println("Village: village of God and paradise");
                break;
            default:
                System.out.println("Unknown choice!");
        }
    }
}