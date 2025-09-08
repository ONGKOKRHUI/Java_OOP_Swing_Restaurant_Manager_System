import java.util.ArrayList;
import java.util.stream.Collectors;

/**
 * Represents a pizza food item in an order.
 * A pizza can have none or many toppings,
 * its unit price and meal type are
 * determined by the toppings, plus the base price.
 *
 * @author Ong Kok Rhui
 * @version 1.6
 */
public class Pizza extends FoodItem
{

    // Fields
    private ArrayList<PizzaTopping> toppings;

    // Constructors
    /**
     * Default constructor for a Pizza.
     * Initializes an empty list of toppings.
     * The unit price and meal type
     * will be calculated based on added toppings.
     * Quantity is default 1.
     */
    public Pizza()
    {
        super();        // calls FoodItem default constructor
        this.toppings = new ArrayList<>();
    }

    /**
     * Non-default constructor for a Pizza.
     * Creates a Pizza with a specified list of toppings.
     */
    public Pizza(ArrayList<PizzaTopping> toppings)
    {
        super();
        this.toppings = toppings;
    }

    /**
     * Adds a topping to the pizza.
     * then recalculates unit price and meal type.
     * Not used here but useful if editing an order is needed
     * to add toppings on top of previous choices.
     *
     * @param topping The PizzaTopping to add.
     */
    public void addTopping(PizzaTopping topping)
    {
        if (topping != null)
        {
            this.toppings.add(topping);
        }
        // updates unit price and item meal type
        this.calculateUnitPrice();
        this.determineItemMealType();
    }

    /**
     * Calculates the unit price of the pizza.
     * Equation: base food item price +
     * sum of the costs of all added toppings.
     * protected to prevent external access to method while allow inherits
     *
     */
    @Override
    protected void calculateUnitPrice()
    {
        double calculatedPrice = FoodItem.BASE_PRICE;
        for (PizzaTopping topping : this.toppings)
        {
            calculatedPrice += topping.getAdditionalCost();
        }
        this.unitPrice = calculatedPrice;
    }

    /**
     * Determine meal type of the pizza based on toppings.
     * - if any topping is MEAT, the pizza is MEAT.
     * - else if any topping is VEGETARIAN, the pizza is VEGETARIAN.
     * - else (all toppings are VEGAN or no toppings), the pizza is VEGAN.
     * protected to prevent external access to method while allow inherits
     *
     */
    @Override
    protected void determineItemMealType()
    {
        if (this.toppings.isEmpty())
        {
            this.itemMealType = MealType.VEGAN;
            return;
        }

        boolean hasVegetarian = false;

        for (PizzaTopping topping : this.toppings)
        {
            if (topping.getMealType() == MealType.MEAT)
            {
                // if MEAT topping is found, concludes pizza must be MEAT type
                this.itemMealType = MealType.MEAT;
                return;
            }
            if (topping.getMealType() == MealType.VEGETARIAN)
            {
                hasVegetarian = true;
            }
        }
        // the code below only runs if no MEAT topping is found
        if (hasVegetarian)
        {
            this.itemMealType = MealType.VEGETARIAN;
        } else
        {
            this.itemMealType = MealType.VEGAN;
        }
    }


    /**
     * Gets the list of toppings on pizza.
     *
     * @return An ArrayList of PizzaTopping object.
     */
    public ArrayList<PizzaTopping> getToppings()
    {
        return this.toppings;
    }

    /**
     * Sets the list of toppings for pizza.
     * This will replace any existing toppings.
     *
     * @param toppings An ArrayList of PizzaTopping objects.
     */
    public void setToppings(ArrayList<PizzaTopping> toppings)
    {
        if (toppings != null)
        {
            this.toppings = toppings;
        }
        //updates unit price and meal type
        this.calculateUnitPrice();
        this.determineItemMealType();
    }

    /**
     * Return a string representation of the Pizza, including food type,
     * toppings, quantity, unit price, total price, and meal type.
     *
     * @return A formatted string describing the pizza.
     */
    @Override
    public String toString()
    {
        String toppingsString;
        if (this.toppings.isEmpty())
        {
            toppingsString = "No toppings";
        } else
        {
            //stream, map and join the array list of toppings into a String
            toppingsString = this.toppings.stream()
                    .map(PizzaTopping::getDisplayName)
                    .collect(Collectors.joining(", "));
        }
        // formats the output details of a pizza object into a single string
        return String.format(
                "%d x Pizza - Toppings: [%s], Item Meal Type: %s, " +
                        "Unit Price: $%.2f, Total: $%.2f",
                this.quantity, toppingsString,
                this.itemMealType.toString(),
                this.unitPrice, this.getTotalItemPrice()
        );
    }
}