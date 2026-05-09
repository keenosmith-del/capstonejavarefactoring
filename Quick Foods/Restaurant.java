import java.util.ArrayList;

/*
 * Restaurant Class
 * Stores restaurant and order details.
 */

public class Restaurant {

  // restaurant attributes
  private String name;
  private String location;
  private String contactNumber;

  // meal information
  private ArrayList<String> meals;
  private ArrayList<Double> prices;
  private ArrayList<Integer> quantities;

  private String specialInstructions;

  /*
   * constructor for Restaurant object
   */
  public Restaurant(
      String name,
      String location,
      String contactNumber,
      ArrayList<String> meals,
      ArrayList<Double> prices,
      ArrayList<Integer> quantities,
      String specialInstructions) {

    this.name = name;
    this.location = location;
    this.contactNumber = contactNumber;

    this.meals = meals;
    this.prices = prices;
    this.quantities = quantities;

    this.specialInstructions = specialInstructions;
  }

  // getter methods
  public String getName() {
    return name;
  }

  public String getLocation() {
    return location;
  }

  public String getContactNumber() {
    return contactNumber;
  }

  public ArrayList<String> getMeals() {
    return meals;
  }

  public ArrayList<Double> getPrices() {
    return prices;
  }

  public ArrayList<Integer> getQuantities() {
    return quantities;
  }

  public String getSpecialInstructions() {
    return specialInstructions;
  }

  /*
   * calculates total order amount
   */
  public double calculateTotal() {

    double total = 0;

    for (int i = 0; i < meals.size(); i++) {
      total += prices.get(i) * quantities.get(i);
    }

    return total;
  }
}