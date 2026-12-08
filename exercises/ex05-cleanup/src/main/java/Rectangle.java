/**
 * A rectangle with a width and a height.
 */
public class Rectangle {
  private double width;
  private double height;

  /**
   * Creates a rectangle with the given dimensions.
   *
   * @param w the width of the rectangle
   * @param h the height of the rectangle
   */
  public Rectangle(double w, double h) {
    this.width = w;
    this.height = h;
  }

  /**
   * Returns the area of this rectangle.
   *
   * @return the width multiplied by the height
   */
  public double area() {
    return width * height;
  }

  /**
   * Scales the rectangle.
   *
   * @param factor the multiplier applied to both dimensions
   */
  public void scale(double factor) {
    width *= factor;
    height *= factor;
  }

  /**
   * Returns whether this rectangle has a larger area than another.
   *
   * @param other the rectangle to compare against
   * @return true if this rectangle's area is strictly greater than other's
   */
  public boolean isLargerThan(Rectangle other) {
    return area() > other.area();
  }
}
