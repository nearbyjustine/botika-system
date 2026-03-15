public class PharmacyOrderingSystem {
    static final int MAX_PRODUCTS = 16;
    public static void main(String[] args) {
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        productSeeder(MAX_PRODUCTS);
        menuLoop(scanner);
    }

    public static String[] menu = new String[] {
        "View Inventory",
        "Search Product",
        "Add to Cart (by product code)",
        "View Cart",
        "Checkout",
        "Reports & Restock",
        "Exit"
    };

    public static class Inventory {
        String[] productCodes = new String[MAX_PRODUCTS];
        String[] productNames = new String[MAX_PRODUCTS];
        double[] prices = new double[MAX_PRODUCTS];
        int[] stock = new int[MAX_PRODUCTS];
        int[] cartQty = new int[MAX_PRODUCTS];
    }

    public static Inventory inventory = new Inventory();

    public static void logMainMenu(boolean firstTime) {
        System.out.println("\n====================================\n");
        if (firstTime) {
            System.out.println("Welcome to the Pharmacy Ordering System!");
        }
        for (int i = 0; i < menu.length; i++) {
            System.out.println((i + 1) + ". " + menu[i]);
        }
    }

    public static void menuLoop(java.util.Scanner scanner) {
        int option = 0;
        boolean firstTime = true;
        while (true) {
            delayConsole(firstTime ? 1000 : 1500);
            logMainMenu(firstTime);

            firstTime = false;

            System.out.println();
            System.out.print("Enter your choice: ");
            try {
                option = Integer.parseInt(scanner.next().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
                continue;
            }

            System.out.println();

            final int exitOption = 7;

            if (option < 1 || option > menu.length ) {
                System.out.println("Invalid option. Please select a valid menu option.");
                continue;
            }

            switch (option) {
                case 1:
                    viewInventory();
                    break;
                case 2:
                    searchProduct(scanner);
                    break;
                case 3:
                    addToCart(scanner);
                    break;
                case 4:
                    viewCart();
                    break;
                case 5:
                    checkout(scanner);
                    break;
                case 6:
                    reportsAndRestock(scanner);
                    break;
                case exitOption:
                    System.out.println("Thank you for using the Pharmacy Ordering System. Goodbye!");
                    return;
                default:
                    System.out.println("Invalid option. Please select a valid menu option.");
            }
        }
    } 
    
    public static void viewInventory() {
        System.out.printf("%4s | %-8s | %-20s | %8s | %5s%n", "Idx", "Code", "Name", "Price", "Stock");
        System.out.println("--------------------------------------------------------");
        for (int i = 0; i < inventory.productCodes.length; i++) {
            if (inventory.productCodes[i] != null) {
                System.out.printf("%4d | %-8s | %-20s | %8.2f | %5d%n",
                    i + 1,
                    inventory.productCodes[i],
                    inventory.productNames[i],
                    inventory.prices[i],
                    inventory.stock[i]);
            }
        }
    }

    public static int indexOfCode(String code) {
        for (int i = 0; i < inventory.productCodes.length; i++) {
            if (inventory.productCodes[i] != null && inventory.productCodes[i].equalsIgnoreCase(code)) {
                return i;
            }
        }
        return -1;
    }

    public static void addToCart(java.util.Scanner scanner) {
        while (true) {
            delayConsole(1000);
            System.out.print("(Enter 0 to list all products)\nEnter product code to add to cart: ");
            String code = scanner.next();
            if (code.equals("0")) {
                viewInventory();
                System.out.println();
                continue;
            }
            int idx = indexOfCode(code);

            if (idx == -1) {
                System.out.println("Product code not found. Please try again.");
                System.out.println();
                continue;
            }

            int available = inventory.stock[idx] - inventory.cartQty[idx];
            if (available <= 0) {
                System.out.println("No stock available for this product.");
                System.out.println();
                return;
            }

            int qty = 0;
            while (true) {
                System.out.print("Enter quantity to add (Available: " + available + "): ");
                if (scanner.hasNextInt()) {
                    qty = scanner.nextInt();
                    if (qty > 0 && qty <= available) {
                        break;
                    } else {
                        System.out.println("Invalid quantity. Must be between 1 and " + available + ".");
                        System.out.println();
                    }
                } else {
                    System.out.println("Please enter a valid integer.");
                    scanner.next();
                }
            }

            inventory.cartQty[idx] += qty;
            inventory.stock[idx] -= qty;
            System.out.println(qty + " units of " + inventory.productNames[idx] + " added to cart.");
            return;
        }
    }

    public static void viewCart() {
        boolean isEmpty = true;
        for (int i = 0; i < inventory.productCodes.length; i++) {
            if (inventory.productCodes[i] != null && inventory.cartQty[i] > 0) {
                isEmpty = false;
                break;
            }
        }

        if (isEmpty) {
            System.out.println("Your cart is empty.");
            return;
        }

        System.out.printf("%-8s | %-20s | %8s | %4s | %10s%n", "Code", "Name", "Price", "Qty", "Line Total");
        System.out.println("-----------------------------------------------------------------");
        double subtotal = 0;
        for (int i = 0; i < inventory.productCodes.length; i++) {
            if (inventory.productCodes[i] != null && inventory.cartQty[i] > 0) {
                double lineTotal = inventory.prices[i] * inventory.cartQty[i];
                subtotal += lineTotal;
                System.out.printf("%-8s | %-20s | %8.2f | %4d | %10.2f%n",
                    inventory.productCodes[i],
                    inventory.productNames[i],
                    inventory.prices[i],
                    inventory.cartQty[i],
                    lineTotal);
            }
        }
        System.out.println("-----------------------------------------------------------------");
        System.out.printf("%-8s   %-20s   %8s   %4s   %10.2f%n", "", "", "Subtotal:", "", subtotal);
    }

    public static double computeSubtotal() {
        double subtotal = 0;
        for (int i = 0; i < inventory.productCodes.length; i++) {
            if (inventory.productCodes[i] != null && inventory.cartQty[i] > 0) {
                subtotal += inventory.prices[i] * inventory.cartQty[i];
            }
        }
        return subtotal;
    }

    public static void searchProduct(java.util.Scanner scanner) {
        scanner.nextLine(); 
        System.out.print("Enter keyword to search: ");
        String keyword = scanner.nextLine().trim().toLowerCase();
        boolean found = false;
        System.out.printf("%4s | %-8s | %-20s | %8s | %5s%n", "Idx", "Code", "Name", "Price", "Stock");
        System.out.println("--------------------------------------------------------");
        for (int i = 0; i < inventory.productCodes.length; i++) {
            if (inventory.productCodes[i] != null &&
                    inventory.productNames[i].toLowerCase().contains(keyword)) {
                found = true;
                System.out.printf("%4d | %-8s | %-20s | %8.2f | %5d%n",
                    i + 1,
                    inventory.productCodes[i],
                    inventory.productNames[i],
                    inventory.prices[i],
                    inventory.stock[i]);
            }
        }
        if (!found) {
            System.out.println("No matches.");
        }
    }

    public static void checkout(java.util.Scanner scanner) {
        boolean isEmpty = true;
        for (int i = 0; i < inventory.productCodes.length; i++) {
            if (inventory.productCodes[i] != null && inventory.cartQty[i] > 0) {
                isEmpty = false;
                break;
            }
        }
        if (isEmpty) {
            System.out.println("Your cart is empty. Nothing to checkout.");
            return;
        }

        scanner.nextLine();
        System.out.print("Enter discount code (SENIOR20 / PWD15 / NONE): ");
        String discountInput = scanner.nextLine().trim();

        double discountRate = 0;
        String discountLabel = "0%";
        String discountNote = "";

        if (discountInput.isEmpty() || discountInput.equalsIgnoreCase("NONE")) {
            discountRate = 0;
        } else if (discountInput.equalsIgnoreCase("SENIOR20")) {
            discountRate = 0.20;
            discountLabel = "20%";
        } else if (discountInput.equalsIgnoreCase("PWD15")) {
            discountRate = 0.15;
            discountLabel = "15%";
        } else {
            discountRate = 0;
            discountNote = " (invalid code - no discount applied)";
        }

        double subtotal = computeSubtotal();
        double discount = subtotal * discountRate;
        double total = subtotal - discount;

        System.out.println("\n============= RECEIPT ===============");
        System.out.printf("%-8s | %-20s | %8s | %4s | %10s%n", "Code", "Name", "Price", "Qty", "Line Total");
        System.out.println("-----------------------------------------------------------------");
        for (int i = 0; i < inventory.productCodes.length; i++) {
            if (inventory.productCodes[i] != null && inventory.cartQty[i] > 0) {
                double lineTotal = inventory.prices[i] * inventory.cartQty[i];
                System.out.printf("%-8s | %-20s | %8.2f | %4d | %10.2f%n",
                    inventory.productCodes[i],
                    inventory.productNames[i],
                    inventory.prices[i],
                    inventory.cartQty[i],
                    lineTotal);
            }
        }
        System.out.println("-----------------------------------------------------------------");
        System.out.printf("%-44s %10.2f%n", "Subtotal:", subtotal);
        System.out.printf("%-44s %10.2f%n", "Discount (" + discountLabel + "):" + discountNote, discount);
        System.out.printf("%-44s %10.2f%n", "Total:", total);
        System.out.println("=====================================");

        System.out.print("Proceed with purchase? (Y/N): ");
        String confirm = scanner.nextLine().trim();
        if (confirm.equalsIgnoreCase("Y")) {
            for (int i = 0; i < inventory.productCodes.length; i++) {
                inventory.cartQty[i] = 0;
            }
            System.out.println("Purchase complete! Thank you.");
        } else {
            System.out.println("Checkout cancelled. Cart and stock remain unchanged.");
        }
    }

    public static void reportsAndRestock(java.util.Scanner scanner) {
        while (true) {
            delayConsole(1000);
            System.out.println("\n--- Reports & Restock ---");
            System.out.println("1) Low Stock Report (stock < 5)");
            System.out.println("2) Restock Item (by code)");
            System.out.println("0) Back");
            System.out.println();
            System.out.print("Enter choice: ");
            int choice; 
            try {
                choice = Integer.parseInt(scanner.next().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
                continue;
            }
            System.out.println();
            if (choice == 0) return;
            switch (choice) {
                case 1:
                    lowStockReport();
                    break;
                case 2:
                    restockItem(scanner);
                    break;
                default:
                    System.out.println("Invalid option. Please select 0, 1, or 2.");
            }
        }
    }

    public static void lowStockReport() {
        System.out.printf("%4s | %-8s | %-20s | %8s | %5s%n", "Idx", "Code", "Name", "Price", "Stock");
        System.out.println("--------------------------------------------------------");
        boolean found = false;
        for (int i = 0; i < inventory.productCodes.length; i++) {
            if (inventory.productCodes[i] != null && inventory.stock[i] < 5) {
                found = true;
                System.out.printf("%4d | %-8s | %-20s | %8.2f | %5d%n",
                    i + 1,
                    inventory.productCodes[i],
                    inventory.productNames[i],
                    inventory.prices[i],
                    inventory.stock[i]);
            }
        }
        if (!found) {
            System.out.println("No items with low stock.");
        }
    }

    public static void restockItem(java.util.Scanner scanner) {
        System.out.print("Enter product code to restock: ");
        String code = scanner.next();
        int idx = indexOfCode(code);
        if (idx == -1) {
            System.out.println("Product code not found.");
            return;
        }
        int qty = 0;
        while (true) {
            System.out.print("Enter quantity to add to stock: ");
            try {
                qty = Integer.parseInt(scanner.next().trim());
                if (qty > 0) break;
                System.out.println("Quantity must be a positive number.");
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
        inventory.stock[idx] += qty;
        System.out.println("Restocked " + qty + " units of " + inventory.productNames[idx] +
            ". New stock: " + inventory.stock[idx]);
    }

    public static void productSeeder(int count) {
        String[][] products = {
            { "AMX500", "Amoxicillin 500mg",    "89.75"  },
            { "AZT250", "Azithromycin 250mg",   "155.00" }, 
            { "MET400", "Metformin 400mg",       "45.50"  },
            { "ATR20",  "Atorvastatin 20mg",     "72.00"  },
            { "OMP20",  "Omeprazole 20mg",       "38.25"  },
            { "CET10",  "Cetirizine 10mg",       "22.00"  },
            { "IBU200", "Ibuprofen 200mg",       "18.50"  },
            { "PCT500", "Paracetamol 500mg",     "12.75"  },
            { "MET50",  "Metronidazole 500mg",   "60.00"  },
            { "ASP81",  "Aspirin 81mg",          "15.00"  },
            { "AML5",   "Amlodipine 5mg",        "55.00"  },
            { "LOS50",  "Losartan 50mg",         "65.00"  },
            { "SIM20",  "Simvastatin 20mg",      "70.00"  },
            { "LEV500", "Levofloxacin 500mg",    "180.00" },
            { "DXM15",  "Dextromethorphan 15mg", "30.00"  },
            { "VIT500", "Vitamin C 500mg",       "10.00"  },
        };

        int limit = Math.min(count, products.length);
        for (int i = 0; i < limit; i++) {
            inventory.productCodes[i] = products[i][0];
            inventory.productNames[i] = products[i][1];
            inventory.prices[i]       = Double.parseDouble(products[i][2]);
            inventory.stock[i]        = 0 + (int)(Math.random() * 20);
            inventory.cartQty[i]      = 0;
        }
    }

    public static void delayConsole(long time) {
        long startTime = System.currentTimeMillis();

        try {
            Thread.sleep(time);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Thread was interrupted: " + e.getMessage());
        }
    }
}
