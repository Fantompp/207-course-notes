/**
 * Represents a rectangle width and height.
 */
public class Rectangle {
  private double width;
  private double height;

  /**
   * Creates a Rectangle object with specified width and height.
   *
   * @param w Width of created rectangle.
   * @param h Height of created rectangle.
   */
  public Rectangle(double w, double h) {
    this.width = w;
    this.height = h;
  }

  /**
   * Returns the area of the rectangle.
   *
   * @return Returns the area, calculated by width times height.
   */
  public double area() {
    return width * height;
  }

  /**
   * Scales the rectangle by a constant factor.
   *
   * @param factor The number that the side lengths are multiplied by.
   */
  public void scale(double factor) {
    width = width * factor;
    height = height * factor;
  }

  /**
   * Returns whether this rectangle is bigger than other rectangle.
   *
   * @param other the rectangle to compare to.
   * @return Returns true if this rectangle is bigger, false otherwise.
   */
  public boolean isLargerThan(Rectangle other) {
    return area() > other.area();
  }
}
