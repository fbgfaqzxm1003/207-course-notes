/**
 * A rectangle with dimensions that can be scaled.
 */
public class Rectangle {
  private double width;
  private double height;

  /**
  * Creates a rectangle with the given dimensions.
  *
  * @param width the width of the rectangle
  * @param height the height of the rectangle
  */
  public Rectangle(double width, double height) {
    this.width = width;
    this.height = height;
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
  * Scales both dimensions by the given factor.
  *
  * @param factor the multiplier for the width and height
  */
  public void scale(double factor) {
    width *= factor;
    height *= factor;
  }

  /**
  * Compares this rectangle's area with another rectangle's area.
  *
  * @param other the rectangle to compare with
  * @return whether this rectangle has a strictly larger area
  */
  public boolean isLargerThan(Rectangle other) {
    return area() > other.area();
  }
}
