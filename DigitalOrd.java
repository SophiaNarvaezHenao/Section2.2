import java.util.*;

public class DigitalOrd extends OrderProcessor {

    @Override
    public void process() {
        Scanner sc = new Scanner(System.in);

        System.out.println("\n=== DIGITAL CATALOG ===");
        System.out.println("1. Hollow Knight");
        System.out.println("2. Stardew Valley");
        System.out.println("3. Omori");
        System.out.print("Select your game: ");
        int option = sc.nextInt();
        sc.nextLine();

        String game = switch(option) {
            case 1 -> "Hollow Knight";
            case 2 -> "Stardew Valley";
            case 3 -> "Omori";
            default -> "Unknow Game";
        };

        System.out.print("Enter your email address: ");
        String mail = sc.nextLine();

        String licence = generateLicence();

        System.out.println("\nProcessing digital purchase...");
        System.out.println("Generating licence for " + game + "...");
        System.out.println("Enviando correo a " + mail + "...");

        System.out.println("\n=== Mail ===");
        System.out.println("For: " + mail);
        System.out.println("Subject: Your purchase of " + game);
        System.out.println("Content:");
        System.out.println("Thank you for your purchase. Here is your license:");
        System.out.println("LIC-" + licence);
    }

    private String generateLicence() {
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        Random r = new Random();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 15; i++) {
            sb.append(chars.charAt(r.nextInt(chars.length())));
        }
        return sb.toString();
    }
}
