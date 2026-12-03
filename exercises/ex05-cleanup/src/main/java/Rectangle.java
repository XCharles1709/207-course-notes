/**
 * Exercise 5 — Clean it up (CheckStyle and JavaDoc).
 *
 * <p>Fix every violation — adjust the formatting and write proper JavaDoc
 * (@param, @return) — until {@code checkstyle:check} reports 0 violations.</p>
 *
 * <p>Re-run the tests to confirm you didn't change the behaviour. Both commands
 *  * should pass.</p>
 */
public class Rectangle {

  private double width;
  private double height;

  /**
   * Creates a Rectangle that has the given width and height.
   *
   * @param w the Rectangle's width
   * @param h the Rectangle's height
   */
  public Rectangle(double w, double h) {
    this.width = w;
    this.height = h;
  }

  /**
   * Return the area of this rectangle as its width * height.
   *
   * @return the area of this rectangle
   */
  public double area() {
    return width * height;
  }

  /**
   * Scales both the rectangle's height and width by a given factor.
   *
   * @param factor the factor by which the rectangle's dimensions are scaled
   */
  public void scale(double factor) {
    width = width * factor;
    height = height * factor;
  }

  /**
   * Retuen whether this rectangle is larger than another given rectangle in area.
   *
   * @param other the rectangle to compare with
   * @return a boolean value representing whether the rectangle is larger
   */
  public boolean isLargerThan(Rectangle other) {
    return area() > other.area();
  }
}
