import java.util.*;

public class PhysicalOrd extends OrderProcessor {

    private int inventary= 10;

    @Override
    public void process() {

        Scanner sc = new Scanner(System.in);

        System.out.println("\n=== PHYSICAL CATALOG ===");
        System.out.println("1. God of War");
        System.out.println("2. Elden Ring");
        System.out.println("3. Zelda Breath of the Wild");
        System.out.print("Choose your game: ");
        int option = sc.nextInt();
        sc.nextLine();

        String game = switch(option) {
            case 1 -> "God of War";
            case 2 -> "Elden Ring";
            case 3 -> "Zelda Breath of the Wild";
            default -> "Juego desconocido";
        };

        if (inventary <= 0) {
            System.out.println("We apologize, there is no inventory available.");
            return;
        }

        inventary--;
        System.out.println("Updated inventory. Remaining: " + inventary);

        System.out.print("Enter your address: ");
        String direction = sc.nextLine();

        System.out.println("\nWhere will the shipment be sent?");
        System.out.println("1. Within Medellin");
        System.out.println("2. Outside Medellin but within Colombia");
        System.out.println("3. Outside Colombia");
        System.out.print("Select: ");
        int zone = sc.nextInt();
        int cost= switch(zone) {
            case 1 -> 5000;
            case 2 -> 15000;
            case 3 -> 50000;
            default -> 0;
        };
        System.out.println("\nProcessing physical purchase...");
        System.out.println("Packaging " + game + "...");
        System.out.println("Sending to: " + direction);
        System.out.println("Total shipping cost: $" + cost);
    }
}
