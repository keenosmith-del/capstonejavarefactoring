import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Formatter;
import java.util.ArrayList;

/*
 * Main Class
 * Food Quick delivery system refactored.
 * Captures customer and restaurant details, selects the best driver, generates an invoice.
 * Demonstrates error handling, defensive programming and refactoring
 */

public class Main {

  public static void main(String[] args) {

    // create scanner object
    Scanner scanner = new Scanner(System.in);

    // customer details
    System.out.println("\nCustomer Details\n");

    int orderNumber = 0;

    /*
     * exception handling for order number input
     */
    try {

      System.out.print("Enter order number: ");
      orderNumber = scanner.nextInt();
      scanner.nextLine();

    } catch (Exception e) {

      System.out.println("Invalid order number entered.");
      scanner.close();
      return;
    }

    System.out.print("Enter customer name: ");
    String customerName = scanner.nextLine();

    System.out.print("Enter contact number: ");
    String contactNumber = scanner.nextLine();

    System.out.print("Enter address: ");
    String address = scanner.nextLine();

    System.out.print("Enter location (city): ");
    String customerLocation = scanner.nextLine();

    System.out.print("Enter email: ");
    String email = scanner.nextLine();

    // create customer object
    Customer customer = new Customer(
        orderNumber,
        customerName,
        contactNumber,
        address,
        customerLocation,
        email);

    // restaurant details
    System.out.println("\nRestaurant Details\n");

    System.out.print("Enter restaurant name: ");
    String restaurantName = scanner.nextLine();

    System.out.print("Enter restaurant location: ");
    String restaurantLocation = scanner.nextLine();

    System.out.print("Enter restaurant contact number: ");
    String restaurantContact = scanner.nextLine();

    // meal details
    System.out.println("\nMeal Order\n");

    ArrayList<String> meals = new ArrayList<>();
    ArrayList<Double> prices = new ArrayList<>();
    ArrayList<Integer> quantities = new ArrayList<>();

    while (true) {

      System.out.print("Enter meal name (or type 'done' to finish): ");
      String meal = scanner.nextLine();

      // stop adding meals
      if (meal.equalsIgnoreCase("done")) {
        break;
      }

      try {

        System.out.print("Enter meal price: ");
        double price = scanner.nextDouble();

        System.out.print("Enter quantity: ");
        int quantity = scanner.nextInt();
        scanner.nextLine();

        // add meal information
        meals.add(meal);
        prices.add(price);
        quantities.add(quantity);

      } catch (Exception e) {

        System.out.println("Invalid meal price or quantity.");
        scanner.nextLine();
      }
    }

    /*
     * validation to ensure meals exist
     */
    if (meals.isEmpty()) {

      System.out.println("No meals entered.");
      scanner.close();
      return;
    }

    // special instructions
    System.out.println("\nSpecial Instructions\n");

    System.out.print("Enter special instructions: ");
    String instructions = scanner.nextLine();

    // create restaurant object
    Restaurant restaurant = new Restaurant(
        restaurantName,
        restaurantLocation,
        restaurantContact,
        meals,
        prices,
        quantities,
        instructions);

    // store driver objects
    ArrayList<Driver> drivers = new ArrayList<>();

    /*
     * read drivers.txt file
     */
    try {

      File file = new File("drivers.txt");

      Scanner fileScanner = new Scanner(file);

      while (fileScanner.hasNextLine()) {

        String line = fileScanner.nextLine();

        String[] parts = line.split(",");

        // validate file format
        if (parts.length >= 3) {

          String driverName = parts[0].trim();
          String driverLocation = parts[1].trim();

          int driverLoad = 0;

          /*
           * exception handling for driver load
           */
          try {

            driverLoad = Integer.parseInt(parts[2].trim());

          } catch (Exception e) {

            continue;
          }

          // add driver to list
          drivers.add(
              new Driver(
                  driverName,
                  driverLocation,
                  driverLoad));
        }
      }

      fileScanner.close();

    } catch (FileNotFoundException e) {

      System.out.println("drivers.txt not found.");
      scanner.close();
      return;
    }

    // find best driver
    Driver bestDriver = null;

    for (Driver driver : drivers) {

      if (driver.getLocation().equalsIgnoreCase(
          restaurant.getLocation())) {

        if (bestDriver == null
            || driver.getLoad() < bestDriver.getLoad()) {

          bestDriver = driver;
        }
      }
    }

    /*
     * generate invoice.txt
     */
    try {

      Formatter writer = new Formatter("invoice.txt");

      // no available driver
      if (bestDriver == null) {

        writer.format(
            "Sorry! Our drivers are too far away "
                + "from you to deliver in your area.%n");

      } else {

        // customer details
        writer.format("%s%n%n", customer.toString());

        // restaurant details
        writer.format(
            "You have ordered the following from "
                + "%s in %s:%n",
            restaurant.getName(),
            restaurant.getLocation());

        // write meals
        for (int i = 0; i < restaurant.getMeals().size(); i++) {

          writer.format(
              "%d x %s (R%.2f)%n",
              restaurant.getQuantities().get(i),
              restaurant.getMeals().get(i),
              restaurant.getPrices().get(i));
        }

        writer.format("%n");

        // special instructions
        writer.format(
            "Special instructions: %s%n%n",
            restaurant.getSpecialInstructions());

        // total amount
        writer.format(
            "Total: R%.2f%n%n",
            restaurant.calculateTotal());

        // driver details
        writer.format(
            "%s is nearest to the restaurant. "
                + "They will be delivering your order "
                + "to you at:%n",
            bestDriver.getName());

        writer.format(
            "%s%n%n",
            customer.getAddress());

        // restaurant contact
        writer.format(
            "If you need to contact the restaurant, "
                + "their number is %s.%n",
            restaurant.getContactNumber());
      }

      writer.close();

      System.out.println("\nInvoice created successfully.");

    } catch (FileNotFoundException e) {

      System.out.println("Error writing invoice file.");
    }

    // close scanner
    scanner.close();
  }
}