import java.util.ArrayList;

/**
 * Represents a customer's takeaway order.
 * Consists of customer details, a list of food items (each with quantity)
 * a calculated subtotal, discount, final total, and order meal type
 *
 * @author Ong Kok Rhui
 * @version 1.7
 */
public class Order
{
    private Customer customer;
    private final ArrayList<FoodItem> foodItems;
    private double subTotal; // sum of (UnitPrice * Quantity) of all food
    private double discountAmount;
    private double finalTotalCost; // subTotal - discountAmount
    private MealType orderMealType;

    // Discount constants
    public static final double PIZZA_TOPPING_DISCOUNT_PERCENTAGE = 0.10;  // 10%
    public static final int PIZZA_TOPPING_THRESHOLD = 2; // more than 2 toppings
    public static final double MARINARA_PASTA_DISCOUNT_PERCENTAGE = 0.15; // 15%
    public static final double ORDER_COST_THRESHOLD = 100.0;   // $100
    public static final double ORDER_COST_DISCOUNT_PERCENTAGE = 0.05;     // 5%

    /**
     * Default constructor for Order.
     * Initializes a new Customer object
     * Initializes an empty list of food items.
     * Costs and meal type are set to default value.
     *
     */
    public Order()
    {
        this.customer = new Customer();
        this.foodItems = new ArrayList<>();
        this.subTotal = 0.0;
        this.discountAmount = 0.0;
        this.finalTotalCost = 0.0;
        this.orderMealType = MealType.VEGAN;
    }

    /**
     * Non-default constructor for Order
     * Constructs Order for a specific customer.
     * Initializes with a given Customer object
     *
     * @param customer The Customer placing the order.
     */
    public Order(Customer customer)
    {
        this.customer = customer;
        this.foodItems = new ArrayList<>();
        this.subTotal = 0.0;
        this.discountAmount = 0.0;
        this.finalTotalCost = 0.0;
        this.orderMealType = MealType.VEGAN;
    }

    /**
     * Adds a food item to the order.
     * then update all costs and the meal type of the order by recalculating
     *
     * @param item the FoodItem to add to the order.
     */
    public void addFoodItem(FoodItem item)
    {
        if (item != null)
        {
            this.foodItems.add(item);
            // updates costs, discounts, and meal type
            this.updateOrderDetails();
        }
    }

    /**
     * Applies all relevant discounts to the order.
     * Calculates item-specific discounts and the overall order discount.
     * sets discountAmount and finalTotalCost
     *
     */
    public void applyDiscounts()
    {
        //get total discounts on individual food items
        double itemSpecificDiscountTotal = getItemSpecificDiscountTotal();
        // overall order discount (applied on subTotal)
        double orderLevelDiscount = 0.0;
        if (this.subTotal > ORDER_COST_THRESHOLD)
        {
            orderLevelDiscount = this.subTotal * ORDER_COST_DISCOUNT_PERCENTAGE;
        }
        this.discountAmount = itemSpecificDiscountTotal + orderLevelDiscount;
        this.finalTotalCost = this.subTotal - this.discountAmount;
    }

    /**
     * Calculates the subtotal of the order by summing the total prices
     * (unit price * quantity) of all food items
     *
     */
    private void calculateSubTotal()
    {
        double currentSubTotal = 0.0;
        for (FoodItem item : this.foodItems)
        {
            currentSubTotal += item.getTotalItemPrice();
        }
        this.subTotal = currentSubTotal;
    }

    /**
     * Determines the order meal type based on its food items.
     * - If any food item is MEAT, the order is MEAT.
     * - Else if any item is VEGETARIAN, the order is VEGETARIAN.
     * - else (all items VEGAN or order is empty), the order is VEGAN.
     *
     */
    private void determineOrderMealType()
    {
        if (this.foodItems.isEmpty())
        {
            this.orderMealType = MealType.VEGAN;
            return;
        }
        boolean hasVegetarian = false;

        for (FoodItem item : this.foodItems)
        {
            MealType itemType = item.getItemMealType();
            if (itemType == MealType.MEAT)
            {
                // concludes the order as MEAT type and returns
                this.orderMealType = MealType.MEAT;
                return;
            }
            if (itemType == MealType.VEGETARIAN)
            {
                hasVegetarian = true;
            }
        }
        // order is not MEAT type
        if (hasVegetarian)
        {
            this.orderMealType = MealType.VEGETARIAN;
        } else
        {
            this.orderMealType = MealType.VEGAN;
        }
    }

    /**
     * Gets the customer who made this order.
     *
     * @return The Customer object.
     */
    public Customer getCustomer()
    {
        return this.customer;
    }

    /**
     * Gets the total discount amount applied to this order.
     *
     * @return The total discount amount.
     */
    public double getDiscountAmount()
    {
        //ensure total discount is calculated and updated
        applyDiscounts();
        return this.discountAmount;
    }

    /**
     * Gets the final total cost of order (after discount).
     *
     * @return The final total cost of the order.
     */
    public double getFinalTotalCost()
    {
        // ensures final cost excludes discounted amount
        applyDiscounts();
        return this.finalTotalCost;
    }

    /**
     * Gets the list of food items in this order.
     *
     * @return An ArrayList of FoodItem objects.
     */
    public ArrayList<FoodItem> getFoodItems()
    {
        return this.foodItems;
    }

    /**
     * calculates the total discount applicable on
     * specific food items or combination of food items and toppings
     *
     * @return total discounts on specific items
     */
    private double getItemSpecificDiscountTotal()
    {
        double itemSpecificDiscountTotal = 0.0;
        for (FoodItem item : this.foodItems)
        {
            // get the base total cost of the food item
            double itemBaseTotal = item.getTotalItemPrice();
            // discount is applied to pizzas with number of toppings > threshold
            if (item instanceof Pizza pizza)
            {
                if (pizza.getToppings().size() > PIZZA_TOPPING_THRESHOLD)
                {
                    itemSpecificDiscountTotal +=
                            itemBaseTotal * PIZZA_TOPPING_DISCOUNT_PERCENTAGE;
                }
                // discount is applied to pastas with MARINARA topping
            } else if (item instanceof Pasta pasta)
            {
                if (pasta.getTopping() == PastaTopping.MARINARA)
                {
                    itemSpecificDiscountTotal +=
                            itemBaseTotal * MARINARA_PASTA_DISCOUNT_PERCENTAGE;
                }
            }
        }
        return itemSpecificDiscountTotal;
    }

    /**
     * Gets the meal type of this order.
     *
     * @return The MealType of the entire order.
     */
    public MealType getOrderMealType()
    {
        // update meal type before returning
        determineOrderMealType();
        return this.orderMealType;
    }

    /**
     * Gets the subtotal of this order (before discount).
     *
     * @return The subtotal of the order.
     */
    public double getSubTotal()
    {
        // ensures updated subtotal
        calculateSubTotal();
        return this.subTotal;
    }

    /**
     * Sets the customer of this order.
     *
     * @param customer The Customer who made this order.
     */
    public void setCustomer(Customer customer)
    {
        // excepts null input by using default Customer constructor
        this.customer = customer != null ? customer : new Customer();
    }

    public void setDiscountAmount(double discountAmount)
    {
        this.discountAmount = discountAmount;
    }

    public void setFinalTotalCost(double finalTotalCost)
    {
        this.finalTotalCost = finalTotalCost;
    }

    public void setOrderMealType(MealType mealType)
    {
        this.orderMealType = mealType;
    }

    public void setSubTotal(double subTotal)
    {
        this.subTotal = subTotal;
    }

    /**
     * Returns a comprehensive string representation of the Order.
     * Includes customer details, food items, subtotal, discount,
     * final cost, and order meal type.
     *
     * @return A formatted string describing the entire order.
     */
    @Override
    public String toString()
    {
        // refresh calculations of order details beforehand
        updateOrderDetails();

        StringBuilder sb = new StringBuilder();
        sb.append("--- ORDER DETAILS ---\n");
        sb.append(this.customer.toString()).append("\n\n");
        sb.append("Items:\n");
        if (this.foodItems.isEmpty())
        {
            sb.append("  No items in this order.\n");
        } else
        {
            for (FoodItem item : this.foodItems)
            {
                sb.append("  - ").append(item.toString()).append("\n");
            }
        }
        // align formatting details of cost display
        sb.append("\n");
        sb.append(String.format("Subtotal:              $%.2f\n",
                this.subTotal));
        sb.append(String.format("Discount Applied:      $%.2f\n",
                this.discountAmount));
        sb.append(String.format("Final Total:           $%.2f\n",
                this.finalTotalCost));
        sb.append("Overall Order Meal Type: ").append(
                this.orderMealType.toString()).append("\n");
        sb.append("---------------------\n");
        // converts string builder to String
        return sb.toString();
    }

    /**
     * Recalculates subtotal, applies discounts, final cost, and order meal type.
     * Will be called whenever items are added/removed or quantities change.
     *
     */
    public void updateOrderDetails()
    {
        calculateSubTotal();
        applyDiscounts(); // set discountAmount and finalTotalCost
        determineOrderMealType();
    }
}