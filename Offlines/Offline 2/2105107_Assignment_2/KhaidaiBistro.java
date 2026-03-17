import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// Component Interface
interface Component {
    String getName();
    double getPrice();
}

// Leaf Class - Item
class Item implements Component {
    private String name;
    private double price;

    public Item(String name, double price) {
        this.name = name;
        this.price = price;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public double getPrice() {
        return price;
    }
}

// Composite Class - Combo
class Combo implements Component {
    private String name;
    private List<Component> items = new ArrayList<>();
    private double discount = 0;
    private List<Component> freeItems = new ArrayList<>();
    private double price;
    private boolean fixed_price=false;
    public Combo(String name) {
        this.name = name;
    }
    public Combo(String name,double price) {
        this.name = name;
        this.price=price;
        this.fixed_price=true;
    }

    public void add(Component component) {
        items.add(component);
        // this.price=getPrice();
    }

    public void remove(Component component) {
        items.remove(component);
    }

    public void setDiscount(double percentage) {
        discount = percentage;
    }

    public double getDiscount() { // Add this method
        return discount;
    }

    public void addFreeItem(Component item) {
        items.add(item);
        freeItems.add(item);
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public double getPrice() {
        if(fixed_price==true){
            return this.price;
        }
        double freeitemprices=getFreeItemsPrice();
        // System.out.println("freeitem price: inget price "+freeitemprices );
        double total = items.stream().mapToDouble(Component::getPrice).sum()-freeitemprices;
        return total - (total * (discount / 100)); // Apply discount
    }

    private double getFreeItemsPrice(){
        double total = freeItems.stream().mapToDouble(Component::getPrice).sum();
        // System.out.println("free item prices "+this.name+" "+total);
        return total;
    
    }

    public List<String> getItems() {
        List<String> itemsList = new ArrayList<>();
        for (Component item : items) {
            itemsList.add(item.getName());
        }
        if (!freeItems.isEmpty()) {
            for (Component freeItem : freeItems) {
                itemsList.add(freeItem.getName() + "(Free!!!)");
            }
        }
        return itemsList;
    }
}


// Menu Class
class Menu {
    private List<Component> items = new ArrayList<>();
    // private List<Combo> combos = new ArrayList<>();

    public void addItem(Component item) {
        items.add(item);
    }

    // public void addCombo(Combo combo) {
    //     combos.add(combo);
    // }

    public List<Component> getItems() { // Add this method
        return items;
    }

    public void viewMenu() {
        System.out.println("Menu:");
        for (Component item : items) {
            System.out.println(item.getName() + " - " + item.getPrice() + "tk");
        }
        // for (Combo combo : combos) {
        //     System.out.println(combo.getName() + " - " + combo.getPrice() + "tk");
        // }
    }
}

// Main Class
public class KhaidaiBistro {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Create menu
        Menu menu = new Menu();
        menu.addItem(new Item("Burger", 300));
        menu.addItem(new Item("Fries", 100));
        menu.addItem(new Item("Wedges", 150));
        menu.addItem(new Item("Shawarma", 200));
        menu.addItem(new Item("Drink", 25));

        Combo combo1 = new Combo("Combo1(Burger+Fries+Drink)",400);
        combo1.add(menu.getItems().get(0)); // Add Burger
        combo1.add(menu.getItems().get(1)); // Add Fries
        combo1.add(menu.getItems().get(4)); // Add Drink
        menu.addItem(combo1);

        Combo combo2 = new Combo("Combo2(Shawarma+Drink)",215);
        combo2.add(menu.getItems().get(3)); // Add Shawarma
        combo2.add(menu.getItems().get(4)); // Add Drink
        menu.addItem(combo2);

        // View initial menu
        menu.viewMenu();

        // Create a new combo
        System.out.println("Press 1 to create a combo, 2 to view menu and 0 to exit:");
        int choice = scanner.nextInt();

        while (choice != 0) {
            if (choice == 1) {
                System.out.print("Enter the name of the combo: ");
                String comboName = scanner.next();
                Combo newCombo = new Combo(comboName);

                System.out.println("Available commands:\n1. Add item\n2. Remove item\n3. Free item\n4. Discount\n5. Done");

                while (true) {
                    System.out.print("Enter command (1-5): ");
                    int command = scanner.nextInt();
                    scanner.nextLine(); // Consume newline

                    if (command == 5) { // Done
                        break;
                    } else if (command == 1) { // Add item
                        System.out.print("Enter item name to add (e.g., Combo1, Burger, Fries): ");
                        String itemName = scanner.nextLine().replaceAll("\\s+", "").toLowerCase();

                        switch (itemName) {
                            case "combo1":
                                newCombo.add(combo1);
                                break;
                            case "combo2":
                                newCombo.add(combo2);
                                break;
                            case "burger":
                                newCombo.add(new Item("Burger", 300));
                                break;
                            case "fries":
                                newCombo.add(new Item("Fries", 100));
                                break;
                            case "wedges":
                                newCombo.add(new Item("Wedges", 150));
                                break;
                            case "shawarma":
                                newCombo.add(new Item("Shawarma", 200));
                                break;
                            case "drink":
                                newCombo.add(new Item("Drink", 25));
                                break;
                            default:
                                System.out.println("Item not found!");
                        }
                    } else if (command == 2) { // Remove item
                        System.out.print("Enter item name to remove: ");
                        String itemName =   scanner.nextLine().replaceAll("\\s+", "").toLowerCase();
                        // newCombo.remove(new Combo(itemName));
                        System.out.println("Remove feature not implemented yet.");
                    } else if (command == 3) { // Free item
                        System.out.print("Enter free item name: ");
                        String itemName = scanner.nextLine();
                        switch (itemName) {
                            case "combo1":
                                newCombo.addFreeItem(combo1);
                                break;
                            case "combo2":
                                newCombo.addFreeItem(combo2);
                                break;
                            case "burger":
                                newCombo.addFreeItem(new Item("Burger", 300));
                                break;
                            case "fries":
                                newCombo.addFreeItem(new Item("Fries", 100));
                                break;
                            case "wedges":
                                newCombo.addFreeItem(new Item("Wedges", 150));
                                break;
                            case "shawarma":
                                newCombo.addFreeItem(new Item("Shawarma", 200));
                                break;
                            case "drink":
                                newCombo.addFreeItem(new Item("Drink", 25));
                                break;
                            default:
                                System.out.println("Item not found!");
                        }
                        
                    } else if (command == 4) { // Discount
                        System.out.print("Enter discount percentage: ");
                        double discount = scanner.nextDouble();
                        scanner.nextLine(); // Consume newline
                        newCombo.setDiscount(discount);
                    } else {
                        System.out.println("Invalid command. Please enter a number between 1 and 5.");
                    }
                }
                // Add the new combo to the menu
                menu.addItem(newCombo);

                // Display the created combo
                System.out.println("Your combo:");
                System.out.println(newCombo.getName() + " - " + String.join(", ", newCombo.getItems()));
                System.out.println("Total: " + (newCombo.getPrice() / (1 - (newCombo.getDiscount() / 100))) + "tk"); // Original
                                                                                                                     // total
                                                                                                                     // before
                                                                                                                     // discount
                System.out.println("Discount: " + newCombo.getDiscount() + "%");
                System.out.println("Discounted Total: " + newCombo.getPrice() + "tk");

            } else if (choice == 2) {
                // View updated menu
                System.out.println("\nUpdated Menu:");
                menu.viewMenu();
            }

            System.out.println("Press 1 to create a combo, 2 to view menu and 0 to exit:");
            choice = scanner.nextInt();
        }

        scanner.close();
    }
}
