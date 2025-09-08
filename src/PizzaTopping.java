/**
 * Enumeration class
 * Contains the available toppings for pizzas,
 * including their display name, additional cost, and meal type.
 * separated from PastaTopping class to enforce stronger type safety
 * and ensures only pizza toppings are associated with Pizza later
 * and avoid the need for filtering
 *
 * @author Ong Kok Rhui
 * @version 1.3
 */
public enum PizzaTopping
{
    HAM("Ham", 2.00, MealType.MEAT),
    CHEESE("Cheese", 2.00, MealType.VEGETARIAN),
    PINEAPPLE("Pineapple", 2.50, MealType.VEGAN),
    MUSHROOMS("Mushrooms", 2.00, MealType.VEGAN),
    TOMATO_TOPPING("Tomato (Pizza Topping)", 2.00, MealType.VEGAN),
    SEAFOOD("Seafood", 3.50, MealType.MEAT);

    private final String displayName;
    private final double additionalCost;
    private final MealType mealType;

    /**
     * Constructor for a PizzaTopping enum constant.
     * private by default and called automatically for every constant defined
     * since it is used internally only, there is no different implementations
     * of default and non-default constructor
     *
     * @param displayName    Name of the topping.
     * @param additionalCost Extra cost for this topping.
     * @param mealType       Meal type classification of this topping.
     */
    private PizzaTopping(String displayName, double additionalCost,
                         MealType mealType)
    {
        this.displayName = displayName;
        this.additionalCost = additionalCost;
        this.mealType = mealType;
    }

    /**
     * Gets additional cost of this topping.
     *
     * @return The additional cost.
     */
    public double getAdditionalCost()
    {
        return this.additionalCost;
    }

    /**
     * Gets display name of this topping.
     *
     * @return The display name.
     */
    public String getDisplayName()
    {
        return this.displayName;
    }

    /**
     * Gets the display name of the topping
     * together with additional cost.
     *
     * @return The formatted string with name and price.
     */
    public String getDisplayWithPrice()
    {
        return String.format("%s (+ $%.2f)", this.displayName,
                this.additionalCost);
    }

    /**
     * Gets meal type of this topping.
     *
     * @return The meal type.
     */
    public MealType getMealType()
    {
        return this.mealType;
    }

    // setters are NOT implemented as enum values have final attributes
    // which are immutable upon initialisation

    /**
     * Returns the display name of the topping.
     * Default toString implemented for easier debugging
     * @return The display name of the topping.
     */
    @Override
    public String toString()
    {
        return this.displayName;
    }
}