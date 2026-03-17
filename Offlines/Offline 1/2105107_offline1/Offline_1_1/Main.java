package Offline_1_1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Step 1: Choose the Package
        System.out.println("Choose a package (Basic, Standard, Advanced, Premium): ");
        String packageChoice = scanner.nextLine().toLowerCase();
        
        // Step 2: Select the factory based on the package choice
        TicketingSystemFactory factory = null;
        switch (packageChoice) {
            case "basic":
                factory = new BasicTicketingSystemFactory();
                break;
            case "standard":
                factory = new StandardTicketingSystemFactory();
                break;
            case "advanced":
                factory = new AdvancedTicketingSystemFactory();
                break;
            case "premium":
                factory = new PremiumTicketingSystemFactory();
                break;
            default:
                System.out.println("Invalid package choice.");
                return;
        }

        // Step 3: Create the ticketing system builder
        TicketingSystemBuilder systemBuilder = new TicketingSystemBuilder(factory);

        // Automatically assign the internet option based on the microcontroller used
        // String internetOption = "";
        // if (factory instanceof BasicTicketingSystemFactory || factory instanceof StandardTicketingSystemFactory) {
        //     internetOption = "WiFi or GSM"; // For ATMega32 or Arduino Mega
        // } else if (factory instanceof AdvancedTicketingSystemFactory || factory instanceof PremiumTicketingSystemFactory) {
        //     internetOption = "Ethernet"; // For Raspberry Pi
        // }

        // Step 4: Ask for Web Framework
        System.out.println("Choose a web framework (Django, NodeJS, Ruby): ");
        String webFramework = scanner.nextLine().toLowerCase();
        
        // Step 5: Build the system configuration using the builder
        SystemConfigurationBuilder configBuilder = new SystemConfigurationBuilder()
                .setWebFramework(webFramework);
        
        // Step 6: Build the full ticketing system with configuration
        systemBuilder.withConfiguration(configBuilder).buildSystem();
        
        scanner.close();
    }
}
