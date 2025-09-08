/**
 * Represents a customer with contact details and delivery address.
 * store information about a customer who place order.
 *
 * @author Ong Kok Rhui
 * @version 1.1
 */
public class Customer
{

    private String customerName;
    private String contactNumber;
    private String deliveryAddress;

    /**
     * Default constructor for Customer.
     * initialize all fields to default strings.
     */
    public Customer()
    {
        this.customerName = "Anonymous";
        this.contactNumber = "N/A";
        this.deliveryAddress = "N/A";
    }

    /**
     * non-default constructor for Customer
     * create Customer with specific details.
     *
     * @param customerName      name of the customer.
     * @param contactNumber   contact number of the customer.
     * @param deliveryAddress     delivery address for the customer order.
     */
    public Customer(String customerName, String contactNumber,
                    String deliveryAddress)
    {
        this.customerName = customerName;
        this.contactNumber = contactNumber;
        this.deliveryAddress = deliveryAddress;
    }

    /**
     * Get the contact number of customer.
     *
     * @return The customer's contact number.
     */
    public String getContactNumber()
    {
        return this.contactNumber;
    }

    /**
     * Get name of the customer.
     *
     * @return The customer's name.
     */
    public String getCustomerName()
    {
        return this.customerName;
    }

    /**
     * Get delivery address of the customer.
     *
     * @return The customer's delivery address.
     */
    public String getDeliveryAddress()
    {
        return this.deliveryAddress;
    }

    /**
     * Set contact number for the customer.
     *
     * @param contactNumber The new contact number.
     */
    public void setContactNumber(String contactNumber)
    {
        this.contactNumber = contactNumber;
    }

    /**
     * Set name for the customer.
     *
     * @param customerName The new name for the customer.
     */
    public void setCustomerName(String customerName)
    {
        this.customerName = customerName;
    }

    /**
     * Set delivery address for the customer.
     *
     * @param deliveryAddress The new delivery address.
     */
    public void setDeliveryAddress(String deliveryAddress)
    {
        this.deliveryAddress = deliveryAddress;
    }

    /**
     * Returns a string representation of the Customer's details.
     *
     * @return A formatted string with the customer's name, contact number,
     * and delivery address.
     */
    @Override
    public String toString()
    {
        return String.format(
                "Customer Name: %s, Contact: %s, Address: %s",
                this.customerName,
                this.contactNumber,
                this.deliveryAddress
        );
    }
}