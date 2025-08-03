import java.util.Scanner;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        InvestoryManager manager = new InvestoryManager();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== Inventory Menu ===");
            System.out.println("1. Add Item");
            System.out.println("2. View Items");
            System.out.println("3. Update Quantity");
            System.out.println("4. Delete Item");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    sc.nextLine(); // consume newline
                    System.out.print("Item Name: ");
                    String name = sc.nextLine();
                    System.out.print("Quantity: ");
                    int qty = sc.nextInt();
                    System.out.print("Price: ");
                    double price = sc.nextDouble();
                    manager.addItem(new Item(name, qty, price));
                    break;

                case 2:
                    List<Item> items = manager.getAllItems();
                    for (Item item : items) {
                        System.out.println(item.getId() + " | " + item.getName() + " | Qty: " + item.getQuantity() + " | Price: " + item.getPrice());
                    }
                    break;

                case 3:
                    System.out.print("Enter ID to update: ");
                    int uid = sc.nextInt();
                    System.out.print("New quantity: ");
                    int newQty = sc.nextInt();
                    manager.updateQuantity(uid, newQty);
                    break;

                case 4:
                    System.out.print("Enter ID to delete: ");
                    int did = sc.nextInt();
                    manager.deleteItem(did);
                    break;

                case 5:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
