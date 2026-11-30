package coffeeshop;

import java.util.Scanner;

// STEP 6 · CoffeeShopApp: the game you play. This is the class with main.
//
// It already runs. Click the green arrow next to main and try it.
//
// In Step 6 you finish it. Open UML.md ("Step 6") and the README ("Step 6") for the
// screens and the exact sentences. You add:
//   2 more private fields: shop and order
//   the game loop in run()
//   printBanner(), printMainMenu(), and one method for each menu choice
//
// Then drag check/coffeeshop/CoffeeShopAppTest.java into src/test/java/coffeeshop/ and run it.
// Commit message:  step 6: game loop.

// Built by: Skye Pepp

public class CoffeeShopApp {
    private CoffeeShop shop;
    private Scanner input;
    private Order order;

    // sets up the shop, input and first order
    public CoffeeShopApp(Scanner input) {
        this.input = input;
        shop = new CoffeeShop("Hornet Coffee");
        order = new Order();
    }

    // runs the game until the user closes the shop
    public void run() {
        printBanner();
        boolean running = true;

        while (running) {
            printMainMenu();
            int choice = readNumber("Your choice: ");

            switch (choice) {
                case 1:
                    System.out.print(shop.getMenu());
                    break;

                case 2:
                    addItem();
                    break;

                case 3:
                    removeItem();
                    break;

                case 4:
                    viewOrder();
                    break;

                case 5:
                    useCoupon();
                    break;

                case 6:
                    checkout();
                    break;

                case 7:
                    System.out.print(shop.salesReport());
                    break;

                case 0:
                    running = false;
                    break;

                default:
                    System.out.println(
                            "That is not on the list. Pick 0 to 7.");
            }
        }

        System.out.println("Shop closed. Goodbye!");
    }

    // prints the coffee shop welcome banner
    private void printBanner() {
        System.out.println("   ) ) )");
        System.out.println("  .-----.");
        System.out.println("  |     |]");
        System.out.println("   \\___/");
        System.out.println("HORNET COFFEE");
    }

    // shows the order number and available choices
    private void printMainMenu() {
        System.out.println();
        System.out.println(
                "Order #" + order.getOrderNumber()
                        + " | Items: " + order.getItemCount());
        System.out.println("1. Show the menu");
        System.out.println("2. Add an item");
        System.out.println("3. Remove an item");
        System.out.println("4. View my order");
        System.out.println("5. Use a coupon");
        System.out.println("6. Check out");
        System.out.println("7. Today's sales");
        System.out.println("0. Close the shop");
    }

    // lets the user choose and customize an item
    private void addItem() {
        System.out.print(shop.getMenu());

        int number = readNumber("Item number: ");
        MenuItem picked = shop.getMenu().getItem(number);

        if (picked == null) {
            System.out.println("That item is not on the menu.");
            return;
        }

        if (picked.isDrink()) {
            String answer = readText("Size (S, M, L): ");
            char sizeLetter = 'S';

            if (!answer.isEmpty()) {
                sizeLetter = answer.charAt(0);
            }

            Drink drink = new Drink(
                    picked.getName(),
                    picked.getPrice(),
                    sizeLetter);

            order.addItem(drink);
        } else {
            String answer = readText("Heat it up? (y/n): ");

            boolean heated = answer.equalsIgnoreCase("y")
                    || answer.equalsIgnoreCase("yes");

            Food food = new Food(
                    picked.getName(),
                    picked.getPrice(),
                    heated);

            order.addItem(food);
        }

        System.out.println("Item added.");
    }

    // lets the user remove an item from the order
    private void removeItem() {
        if (order.isEmpty()) {
            System.out.println("Your order is empty.");
            return;
        }

        System.out.print(order);

        int number = readNumber("Item number to remove: ");

        if (order.removeItem(number)) {
            System.out.println("Item removed.");
        } else {
            System.out.println("That item is not in your order.");
        }
    }

    // displays the current order
    private void viewOrder() {
        if (order.isEmpty()) {
            System.out.println("Your order is empty.");
        } else {
            System.out.print(order);
        }
    }

    // asks for a coupon code and applies it if valid
    private void useCoupon() {
        String code = readText("Coupon code: ");

        if (order.applyCoupon(code)) {
            System.out.println("Coupon applied. " + Order.COUPON_PERCENT + "% off.");
        } else {
            System.out.println("Invalid coupon code.");
        }
    }

    // checks out the current order and starts a new one
    private void checkout() {
        if (order.isEmpty()) {
            System.out.println("Your order is empty.");
            return;
        }

        System.out.print(order);

        int tipPercent = readNumber(
                "Tip percent (0, 10, 15, 20): ");

        double total = shop.checkout(order, tipPercent);

        System.out.println(
                "Total: $" + String.format("%.2f", total));

        order = new Order();
    }

    // asks for a number and rejects invalid input
    private int readNumber(String prompt) {
        System.out.print(prompt);

        while (!input.hasNextInt()) {
            input.nextLine();
            System.out.print("Please type a number: ");
        }

        int number = input.nextInt();
        input.nextLine();
        return number;
    }

    // reads the user's text and removes extra spaces
    private String readText(String prompt) {
        System.out.print(prompt);
        return input.nextLine().trim();
    }

    // starts the coffee shop game
    public static void main(String[] args) {
        CoffeeShopApp app = new CoffeeShopApp(new Scanner(System.in));
        app.run();
    }
}
