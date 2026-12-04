/**
 * A rectangle, i.e. a parallelogram with four 90-degree angles.
 */
public class Rectangle {
  private double width;
  private double height;

  /**
   * Constructs a new rectangle.
   *
   * @param w the width of the rectangle
   * @param h the height of the rectangle
   */
  public Rectangle(double w, double h) {
    this.width = w;
    this.height = h;
  }

  /**
   * Returns the area of the rectangle.
   *
   * @return the area (width times height)
   */
  public double area() {
    return width * height;
  }

  /**
   * Scales the rectangle.
   *
   * @param factor the scale factor to multiply the width and height by
   */
  public void scale(double factor) {
    width = width * factor;
    height = height * factor;
  }

  /**
   * Checks if the rectangle is larger than another.
   *
   * @param other the other rectangle to be compared with
   * @return true if this rectangle is larger than the other, false if not
   */
  public boolean isLargerThan(Rectangle other) {
    if (area() > other.area()) {
      return true;
    } else {
      return false;
    }
  }
}
