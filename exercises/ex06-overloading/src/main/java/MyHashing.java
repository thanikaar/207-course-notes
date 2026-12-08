/**
 * Exercise (Chapter 2: Classes) — overloading, constructors, and static methods.
 *
 * "Overloading" means having several methods (or constructors) with the same
 * name that differ in their parameters. Complete the bodies below so the three
 * `hash` methods and the two constructors behave as documented, then run
 * MyHashingTest. Edit only this file.
 *
 * Relevant reading: 2.4. Constructors, 2.5. Overloading methods, 2.7. Static
 * methods.
 */
public class MyHashing { // here we're defining the class

  /** The seed carried by this object; updated by the instance hash methods. */
  private int seed;

  /** A shared constant used by the char-based hash. */
  public static final int MODULO = 42;

  /** Creates a MyHashing whose seed starts at 0. */
  public MyHashing() { // this is the constructor. the name must match the class name.
                       // its job is to initialize objects
    // TODO: this constructor takes no arguments; leave the seed at its default.
    this.seed =  0;
  }
  // this is what it looks like when we create a new object:
  // MyHashing h = new MyHashing();  // calls the constructor; h.seed is now 0

  /**
   * Creates a MyHashing with the given starting seed.
   *
   * @param seed the initial seed value
   */
  public MyHashing(int seed) {
    // TODO: store the parameter in this object's seed field.
    this.seed = seed; // 'this' references the specific instance whose code is running right now.
    // "this" seed is needed cause here writing seed = seed doesn't make sense.
    // "this" is only required when something else with the same name is hiding the field.
  }

  /**
   * Stores {@code value} as the new seed and returns the <em>previous</em> seed.
   *
   * @param value the new seed
   * @return the seed value from before this call
   */
  public int hash(int value) {
    // TODO
    int previous = seed;   // remember the old seed
    seed = value;          // update the field (no "int" in front!)
    return previous;       // return the old one
  }

  /**
   * Stores {@code value} as the new seed and returns the sum of the previous
   * seed and {@code value}, taken modulo {@link #MODULO}. (A char used in
   * arithmetic is automatically treated as its numeric code, e.g. 'A' is 65.)
   *
   * @param value the new seed, as a character
   * @return (previous seed + value) % MODULO
   */
  public int hash(char value) {
    // TODO
    return (hash((int) value)+value) % MODULO;
  }

  /**
   * Returns the sum of the numeric codes of the characters in {@code value}.
   * This is a static (class) method: it belongs to the class, not to any one
   * object, so it has no seed to read or change.
   *
   * @param value the string to hash
   * @return the sum of the characters' numeric codes
   */
  // An object bundles data (fields) with behavior (methods that work on that data).
  // An instance method needs an object because it works with that object's data (seed).
  // A static method has no object behind it, so it can't touch seed at all.
  public static int hash(String value) {
    // TODO: String.toCharArray() may help.
    int sum = 0;
    char[] char_array = value.toCharArray();
      for (char c : char_array) {
          sum += c;
      }
    return sum;
  }
}
