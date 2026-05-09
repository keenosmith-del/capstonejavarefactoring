/*
 * Driver Class
 * Stores driver information.
 */

public class Driver {

  // driver attributes
  private String name;
  private String location;
  private int load;

  /*
   * constructor for Driver object
   */
  public Driver(String name, String location, int load) {

    this.name = name;
    this.location = location;
    this.load = load;
  }

  // getter methods
  public String getName() {
    return name;
  }

  public String getLocation() {
    return location;
  }

  public int getLoad() {
    return load;
  }
}