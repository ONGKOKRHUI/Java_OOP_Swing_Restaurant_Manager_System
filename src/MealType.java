/**
 * Enumeration class (fixed set of values)
 * represents type classification of a food item or order.
 * contains fixed values: MEAT, VEGETARIAN, VEGAN.
 *
 * @author Ong Kok Rhui
 * @version 1.0
 */
public enum MealType
{
    /**
     * show the item or order contains meat.
     */
    MEAT,

    /**
     * show the item or order has no meat, but may have
     * animal products like dairy or eggs.
     */
    VEGETARIAN,

    /**
     * Show the item or order has no meat and animal products
     */
    VEGAN;

    //no getter, setter and constructors for enumeration class
    //all values are by default public static final
    //accessible by outside classes, and immutable
    //and this class is not meant to be instantiated
}