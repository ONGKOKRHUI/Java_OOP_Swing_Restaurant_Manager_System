/**
 * Represents a pasta food item in an order.
 * A pasta can have maximum 1 topping, and the unit price and
 * meal type are determined by this topping plus the base price.
 *
 * @author Ong Kok Rhui
 * @version 1.6
 */
public class Pasta extends FoodItem
{

    // Fields
    private PastaTopping topping;

    // Constructors
    /**
     * Default constructor for Pasta.
     * Creates plain pasta with no topping. The unit price and meal type
     * will reflect a plain pasta. Quantity is default 1.
     */
    public Pasta()
    {
        super();                // calls FoodItem default constructor
        this.topping = null;
    }

    /**
     * Non-default constructor for Pasta.
     * Creates a pasta with a specified topping.
     */
    public Pasta(PastaTopping topping)
    {
        super();
        this.topping = topping;
    }

    /**
     * Calculates the unit price of the pasta.
     * If a topping is present, the topping cost is added to the base price.
     * else, the price is just the base price.
     * protected to prevent external access to method while allow inherits
     */
    @Override
    protected void calculateUnitPrice()
    {
        double calculatedPrice = FoodItem.BASE_PRICE;
        if (this.topping != null)
        {
            calculatedPrice += this.topping.getAdditionalCost();
        }
        this.unitPrice = calculatedPrice;
    }

    /**
     * Determines meal type of the pasta.
     * If no topping present, the pasta is considered VEGAN.
     * Otherwise, the meal type is determined by the meal type of its topping.
     * because it only has one topping
     * protected to prevent external access to method while allow inherits
     *
     */
    @Override
    protected void determineItemMealType()
    {
        if (this.topping == null)
        {
            this.itemMealType = MealType.VEGAN;
        } else
        {
            this.itemMealType = this.topping.getMealType();
        }
    }

    /**
     * Gets the topping of pasta.
     *
     * @return The PastaTopping, or null if there is no topping.
     */
    public PastaTopping getTopping()
    {
        return this.topping;
    }

    /**
     * Sets the topping for pasta.
     *
     * @param topping The PastaTopping to set. Can be null for plain pasta.
     */
    public void setTopping(PastaTopping topping)
    {
        this.topping = topping;
        this.calculateUnitPrice();
        this.determineItemMealType();
    }

    /**
     * Returns a string representation of the Pasta, including the food type,
     * topping (if present), quantity, unit price, total price, and meal type.
     *
     * @return A formatted string describing the pasta.
     */
    @Override
    public String toString()
    {

        String toppingString = "Plain";
        if (this.topping != null)
        {
            toppingString = this.topping.getDisplayName();
        }
        // formats the output details of a pasta object into a single string
        return String.format(
                "%d x Pasta - Topping: %s, Item Meal Type: %s, " +
                        "Unit Price: $%.2f, Total: $%.2f",
                this.quantity, toppingString,
                this.itemMealType.toString(),
                this.unitPrice, this.getTotalItemPrice()
        );
    }
}