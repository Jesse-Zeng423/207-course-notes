/** A rectangle with a width and height. */
public class Rectangle {
  private double width;
  private double height;

  /**
   * Creates a rectangle.
   *
   * @param width the width
   * @param height the height
   */
  public Rectangle(double width, double height) {
    this.width = width;
    this.height = height;
  }

  /**
   * Returns the area.
   *
   * @return width times height
   */
  public double area() {
    return width * height;
  }

  /**
   * Scales both dimensions.
   *
   * @param factor the scale factor
   */
  public void scale(double factor) {
    width *= factor;
    height *= factor;
  }

  /**
   * Compares the areas.
   *
   * @param other the other rectangle
   * @return whether this rectangle has a larger area
   */
  public boolean isLargerThan(Rectangle other) {
    return area() > other.area();
  }
}
