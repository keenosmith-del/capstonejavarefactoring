/*
 * Customer Class
 * Stores all customer details for a food order.
 */

public class Customer {

  // customer attributes
  private int orderNumber;
  private String name;
  private String contactNumber;
  private String address;
  private String location;
  private String email;

  /*
   * constructor for Customer object
   */
  public Customer(
      int orderNumber,
      String name,
      String contactNumber,
      String address,
      String location,
      String email) {

    this.orderNumber = orderNumber;
    this.name = name;
    this.contactNumber = contactNumber;
    this.address = address;
    this.location = location;
    this.email = email;
  }

  // getter methods
  public int getOrderNumber() {
    return orderNumber;
  }

  public String getName() {
    return name;
  }

  public String getContactNumber() {
    return contactNumber;
  }

  public String getAddress() {
    return address;
  }

  public String getLocation() {
    return location;
  }

  public String getEmail() {
    return email;
  }

  /*
   * returns formatted customer information
   */
  @Override
  public String toString() {

    String output = "Order number: " + orderNumber;
    output += "\nCustomer: " + name;
    output += "\nEmail: " + email;
    output += "\nPhone number: " + contactNumber;
    output += "\nLocation: " + location;

    return output;
  }
}