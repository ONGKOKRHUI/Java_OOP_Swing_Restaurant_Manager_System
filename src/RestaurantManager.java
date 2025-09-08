import java.util.ArrayList;
import java.util.List;

/**
 * Maintains a list of takeaway orders for the restaurant
 * Single responsibility:
 * adding and delivering orders from the maintained order list
 * in First-In-First-Out (FIFO) manner.
 *
 * @author Ong Kok Rhui
 * @version 1.5
 */
public class RestaurantManager
{

    private final ArrayList<Order> orderQueue;

    /**
     * Default constructor for RestaurantManager.
     * Initializes an empty queue for orders queue.
     */
    public RestaurantManager()
    {
        this.orderQueue = new ArrayList<>();
    }

    //no setter for orderQueue field because it is final (immutable)
    //and maintained internally only to ensure data integrity
    //no non-default constructor because this is a manager class
    //which is carries out part of the process of the application
    //does not need external input parameters to initialise

    /**
     * Add a new order to the end (rear) of the order queue.
     *
     * @param order The Order to be added. Must not be null.
     */
    public void addNewOrder(Order order)
    {
        if (order != null)
        {
            // ensure the order's internal calculations are done before adding
            order.updateOrderDetails();
            this.orderQueue.add(order);
        }
    }

    /**
     * Delivers the next order at the front of queue.
     * which is the order that has been in the queue the longest.
     * delivered order is removed from queue.
     *
     * @return The Order that was delivered, or null if the queue is empty.
     */
    public Order deliverNextOrder()
    {
        if (!this.orderQueue.isEmpty())
        {
            return this.orderQueue.removeFirst(); // remove and return first order
        }
        return null; // no orders to deliver
    }

    /**
     * Gets a list of all current orders in the queue (not yet delivered).
     * Returns a new list containing the orders, so modifications to the
     * returned list do not affect the internal queue.
     *
     * @return A new ArrayList containing all current orders.
     */
    public List<Order> getAllOrders()
    {
        // returns a copy of order array list
        // to prevent external modification of the internal list
        return new ArrayList<>(this.orderQueue);
    }

    /**
     * create a formatted string representation of all current orders in the queue.
     * If there are no orders, returns an indicative message.
     *
     * @return A string with all orders details, or a message if queue is empty.
     */
    public String getFormattedAllOrders()
    {
        if (this.orderQueue.isEmpty())
        {
            return "No orders in the queue for now.\n" +
                    "Start adding new orders!";
        }

        StringBuilder sb = new StringBuilder();
        sb.append("--- CURRENT ORDERS IN QUEUE ---\n\n");
        for (int i = 0; i < this.orderQueue.size(); i++)
        {
            sb.append("Order #").append(i + 1).append(":\n");
            sb.append(this.orderQueue.get(i).toString());
            sb.append("\n");
        }
        sb.append("-----------------------------\n");
        return sb.toString();
    }

    /**
     * Check for any orders currently in the queue.
     *
     * @return true if the order queue is not empty, else false.
     */
    public boolean hasOrders()
    {
        return !this.orderQueue.isEmpty();
    }
}