/** Rectangle class. */
public class Rectangle {
  private double width;
  private double height;

  /**
   * constructor. Initializes a new Rectangle with the specified width and height.
   *
   * @param w width
   * @param h height
   */
  public Rectangle(double w, double h) {
    this.width = w;
    this.height = h;
  }

  /**
   * calculates the area of the rectangle.
   *
   * @return the area of the rectangle
   */
  public double area() {
    return width * height;
  }

  /**
   * scales the rectangle.
   *
   * @param factor the factor to scale the rectangle by
   */
  public void scale(double factor) {
    width = width * factor;
    height = height * factor;
  }

  /**
   * checks if this rectangle is larger than another rectangle.
   *
   * @param other the other rectangle to compare to
   * @return true if this rectangle is larger, false otherwise
   */
  public boolean isLargerThan(Rectangle other) {
    if (area() > other.area()) {
      return true;
    }
    return false;
  }
}
