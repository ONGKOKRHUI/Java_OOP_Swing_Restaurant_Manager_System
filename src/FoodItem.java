/**
 * An abstract class which represents food item in an order.
 * Provides a base for specific food items like Pizza and Pasta,
 * and defines common properties and behaviors, including quantity.
 *
 * @author Ong Kok Rhui
 * @version 1.5
 */
public abstract class FoodItem
{

    /**
     * The base price for any food item before toppings or other variations.
     */
    public static final double BASE_PRICE = 11.50;

    /**
     * The calculated price for one unit of food item.
     */
    protected double unitPrice;

    /**
     * The meal type classification of the food item
     */
    protected MealType itemMealType;

    /**
     * The quantity of food item ordered.
     */
    protected int quantity;

    /**
     * Default constructor for FoodItem.
     * Initializes the unit price to the base price
     * Initializes meal type to VEGAN by default.
     * Initializes quantity by default to 1.
     * Subclasses are responsible to recalculate these based on user input later.
     *
     */
    public FoodItem()
    {
        this.unitPrice = BASE_PRICE;
        this.itemMealType = MealType.VEGAN;
        this.quantity = 1;
    }

    /**
     * Non-default constructor for FoodItem.
     */
    public FoodItem(int quantity)
    {
        this.unitPrice = BASE_PRICE;
        this.itemMealType = MealType.VEGAN;
        this.quantity = quantity;
    }

    /**
     * Calculates the price for a single unit of the food item.
     * This method must be implemented by subclasses to account for
     * specific ingredients or toppings. The result is stored in `unitPrice`.
     * protected to prevent external access to method while allow inherits
     *
     */
    protected abstract void calculateUnitPrice();

    /**
     * Determines the meal type of the food item based on toppings (ingredients).
     * This method must be implemented by subclasses (child class).
     * The result is stored in `itemMealType`.
     * protected to prevent external access to method while allow inherits
     *
     */
     protected abstract void determineItemMealType();

    /**
     * Gets the meal type of food item.
     *
     * @return The MealType of food item.
     */
    public MealType getItemMealType()
    {
        // ensure the type is determined before returning
        if (this.itemMealType == null)
        {
            determineItemMealType();
        }
        return this.itemMealType;
    }

    /**
     * Gets the quantity of food item.
     *
     * @return The quantity.
     */
    public int getQuantity()
    {
        return this.quantity;
    }

    /**
     * Gets the total price for the food item (unit price * quantity).
     *
     * @return The total price based on the quantity of this item.
     */
    public double getTotalItemPrice()
    {
        calculateUnitPrice(); // ensure unitPrice is up-to-date
        return this.unitPrice * this.quantity;
    }


    /**
     * Gets the calculated price for one food item.
     *
     * @return The unit price of this food item.
     */
    public double getUnitPrice()
    {
        calculateUnitPrice();  // ensure unitPrice is up-to-date
        return this.unitPrice;
    }

    public void setItemMealType(MealType itemMealType)
    {
        this.itemMealType = itemMealType;
    }

    /**
     * Set the quantity of food item.
     *
     * @param quantity the new quantity (must be at least 1).
     */
    public void setQuantity(int quantity)
    {
        if (quantity >= 1)
        {
            this.quantity = quantity;
        }
    }

    public void setUnitPrice(double unitPrice)
    {
        this.unitPrice = unitPrice;
    }

    /**
     * Returns a string representation of the food item.
     * must be implemented by subclasses to provide details.
     * for display in lists
     *
     * @return A string describing the food item.
     */
    @Override
    public abstract String toString();
}