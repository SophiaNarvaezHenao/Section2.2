import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== VIDEO GAME ===");
        System.out.println("What kind of purchase would you like to make?");
        System.out.println("1. Digital");
        System.out.println("2. Physic");
        System.out.print("Select an option: ");
        String option = sc.nextLine();

        OrderProcessor processor;
        switch (option) {
            case "1":
                processor = new DigitalOrd();
                break;
            case "2":
                processor = new PhysicalOrd();
                break;
            default:
                System.out.println("Invalid option. Exiting...");
                return;
        }
        processor.validateOrder();
        processor.process();
    }
}