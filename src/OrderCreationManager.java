import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/**
 * manage the user interface workflow for creating a new takeaway order.
 * Single responsibility: handle the workflow of creating a new order
 * (customer creation, food configuration, quantity, order confirmation)
 * for the TakeawayApplication driver class
 *
 * @author Ong Kok Rhui
 * @version 2.7
 */
public class OrderCreationManager
{
    private final JFrame parentFrame;
    private final RestaurantManager manager;

    /**
     * Default constructor for OrderCreationManager.
     *
     */
    public OrderCreationManager()
    {
        this.parentFrame = new JFrame();
        this.manager = new RestaurantManager();
    }

    /**
     * Non-default constructor for OrderCreationManager.
     * @param parentFrame main application frame, used as parent for dialogs.
     * @param manager restaurant manager to add the new order to
     */
    public OrderCreationManager(JFrame parentFrame, RestaurantManager manager)
    {
        this.parentFrame = parentFrame;
        this.manager = manager;
    }

    //does not implement getter and setters for fields (not relevant)
    //because this is a manager class that carries out part
    //of a function of an application
    //external excess and modification to its fields will
    //cause data integrity issues

    /**
     * manage configuration of a Pasta item:
     * select toppings and set quantity.
     *
     * @return A configured Pasta object, or null if the user cancels mid-stage
     */
    private Pasta configurePastaItem()
    {
        Pasta pasta = new Pasta();
        //prepare list options of pasta toppings (including Plain)
        List<Object> toppingOptionsList = new ArrayList<>();
        toppingOptionsList.add("Plain (No Topping)");
        toppingOptionsList.addAll(Arrays.asList(PastaTopping.values()));
        JComboBox<Object> toppingComboBox = getObjectJComboBox(toppingOptionsList);
        //show dialog for topping selection using built-in Swing method
        int result = JOptionPane.showConfirmDialog(this.parentFrame, toppingComboBox,
                "Select Pasta Topping (Base: $" +
                        String.format("%.2f", FoodItem.BASE_PRICE) + ")",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

        if (result == JOptionPane.OK_OPTION) //user clicks OK
        {
            Object selected = toppingComboBox.getSelectedItem();
            if (selected instanceof PastaTopping)
            { // a pasta topping is selected
                pasta.setTopping((PastaTopping) selected);
            }
            //Plain is selected
            pasta.calculateUnitPrice();
            pasta.determineItemMealType();
            //explicitly downcast FoodItem returned to Pasta
            //since it must be a pasta object in this case
            return (Pasta) configureFoodItemQuantity(pasta);
        }
        return null; // user selects Cancel
    }

    /**
     * Display a dialog to allow user to choose quantity of a food item.
     * Use "+" and "-" button to adjust quantity.
     *
     * @param item the food item to set quantity
     * @return The FoodItem with updated quantity, or null if user cancel.
     */
    private FoodItem configureFoodItemQuantity(FoodItem item)
    {
        //create panel for choosing quantity dialog
        JPanel quantityPanel = new JPanel(new BorderLayout(5,5));

        //create label for the item in consideration
        String itemDescription;
        if (item instanceof Pizza p)
        {
            String toppingsStr = p.getToppings().isEmpty() ? "Plain" :
                    p.getToppings().stream().map(PizzaTopping::getDisplayName)
                            .collect(Collectors.joining(", "));
            itemDescription = "Pizza: " + toppingsStr;
        } else if (item instanceof Pasta p)
        {
            itemDescription = "Pasta: " +
                    (p.getTopping() != null ? p.getTopping().getDisplayName()
                            : "Plain");
        } else
        {
            itemDescription = "Food Item"; //a generic fallback
        }
        JLabel itemLabel = new JLabel(itemDescription);
        itemLabel.setHorizontalAlignment(SwingConstants.CENTER);

        //another label to display current quantity
        JLabel quantityDisplayLabel = new JLabel(String.valueOf(
                item.getQuantity()), SwingConstants.CENTER);
        quantityDisplayLabel.setFont(new Font("Arial", Font.BOLD, 16));

        //create + and - buttons
        JButton minusButton = new JButton("-");
        JButton plusButton = new JButton("+");

        //create panel to hold buttons and quantity label
        JPanel buttonControlPanel = new JPanel(new FlowLayout());
        buttonControlPanel.add(minusButton);
        buttonControlPanel.add(quantityDisplayLabel);
        buttonControlPanel.add(plusButton);

        // add item and quantity label to quantity panel
        quantityPanel.add(itemLabel, BorderLayout.NORTH);
        quantityPanel.add(buttonControlPanel, BorderLayout.CENTER);

        // array stores a single value (current quantity) to make it mutable
        //must be final to be used in ActionListener
        final int[] currentQuantity = {item.getQuantity()};

        //add action for + and - buttons
        plusButton.addActionListener(event ->
        {
            currentQuantity[0]++;
            quantityDisplayLabel.setText(String.valueOf(currentQuantity[0]));
        });
        minusButton.addActionListener(event ->
        {
            if (currentQuantity[0] > 1)
            {   //minimum 1 quantity
                currentQuantity[0]--;
                quantityDisplayLabel.setText(String.valueOf(currentQuantity[0]));
            }
        });

        //use built-in show confirm dialog from Swing, enabling OK and Cancel
        int result = JOptionPane.showConfirmDialog(this.parentFrame,
                quantityPanel, "Set Quantity for: " +
                        item.getClass().getSimpleName() ,
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

        if (result == JOptionPane.OK_OPTION)
        {
            item.setQuantity(currentQuantity[0]);
            return item;
        }
        return null; //cancel is clicked
    }

    /**
     * Manage configuration of a Pizza item:
     * select toppings and set quantity.
     *
     * @return A configured Pizza object, or null if the user cancels mid-stage
     */
    private Pizza configurePizzaItem()
    {
        Pizza pizza = new Pizza();
        ArrayList<PizzaTopping> selectedToppings = new ArrayList<>();

        //create a panel for topping multi-selection
        JPanel toppingPanel = new JPanel(new GridLayout(0, 1));
        //add checkboxes (with topping details) to panel
        JCheckBox[] checkBoxes = new JCheckBox[PizzaTopping.values().length];
        for (int i = 0; i < PizzaTopping.values().length; i++)
        {
            checkBoxes[i] = new JCheckBox(
                    PizzaTopping.values()[i].getDisplayWithPrice());
            toppingPanel.add(checkBoxes[i]);
        }

        // show dialog for topping selection
        int result = JOptionPane.showConfirmDialog(this.parentFrame, toppingPanel,
                "Select Pizza Toppings (Base: $" +
                        String.format("%.2f", FoodItem.BASE_PRICE) + ")",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

        //user clicks OK
        if (result == JOptionPane.OK_OPTION)
        {
            for (int i = 0; i < PizzaTopping.values().length; i++)
            {
                if (checkBoxes[i].isSelected())
                {
                    selectedToppings.add(PizzaTopping.values()[i]);
                }
            }
            pizza.setToppings(selectedToppings); //set toppings and calculate cost
            return (Pizza) configureFoodItemQuantity(pizza); //upcasting
        }
        return null; //user clicks Cancel
    }

    /**
     * Converts List of Pasta topping (and Plain) and convert into array
     * then populates a JComboBox (dropdown menu)
     * while overriding the default rendering behaviour (how it displays)
     *
     * @return a populated and modified JComboBox of objects (Pasta topping, Plain)
     */
    private JComboBox<Object> getObjectJComboBox(List<Object> toppingOptionsList)
    {
        //converts topping options List to Array
        Object[] toppingOptions = toppingOptionsList.toArray();

        //create JComboBox (dropdown menu) for topping selection
        JComboBox<Object> toppingComboBox = new JComboBox<>(toppingOptions);
        toppingComboBox.setRenderer(new DefaultListCellRenderer()
        {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value,
                    int index, boolean isSelected, boolean cellHasFocus)
            {
                super.getListCellRendererComponent(list, value, index,
                        isSelected, cellHasFocus);
                if (value instanceof PastaTopping)
                { //if item is a PastaTopping enum
                    setText(((PastaTopping) value).getDisplayWithPrice());
                } else
                {  //Plain (no topping)
                    setText(value.toString());
                }
                return this; //return this JLabel rendering component
            }
        });
        return toppingComboBox;
    }

    /**
     * Runs the entire process of adding a new order.
     * including getting customer details, add multiple food items,
     * choosing toppings.
     */
    public void processNewOrder()
    {
        //get validated customer name
        String customerName = InputValidator.getValidatedCustomerInput(this.parentFrame,
                "Enter Customer Name:", "Add Order - Customer Details",
                InputValidator.NAME_PLACEHOLDER, Pattern.compile("^[a-zA-Z ]+$"),
                "Name can only contain letters and spaces.", 3, -1);
        if (customerName == null) return;   // user cancel name input
        //get validated contact number
        String contactNumber = InputValidator.getValidatedCustomerInput(this.parentFrame,
                "Enter Contact Number:", "Add Order - Customer Details",
                InputValidator.CONTACT_PLACEHOLDER, Pattern.compile("^\\d{10,12}$"),
                "Contact number must contain 10 to 12 digits only.", 10, 12);
        if (contactNumber == null) return;
        //get validated address
        String deliveryAddress = InputValidator.getValidatedCustomerInput(
                this.parentFrame, "Enter Delivery Address:",
                "Add Order - Customer Details", InputValidator.ADDRESS_PLACEHOLDER,
                Pattern.compile("^[a-zA-Z0-9\\s.,'-]{5,100}$"),
                "Address must not contain irrelevant symbols", 15, -1);
        if (deliveryAddress == null) return;

        Customer customer = new Customer(customerName, contactNumber, deliveryAddress);
        Order currentOrder = new Order(customer);

        // create a dialog for adding food items
        JDialog addItemsDialog = new JDialog(this.parentFrame,
                "Add Food Items to Order", true);
        addItemsDialog.setSize(600, 450);
        addItemsDialog.setLocationRelativeTo(this.parentFrame);
        addItemsDialog.setLayout(new BorderLayout(10,10));

        // create Jlist to display current items added to current order
        DefaultListModel<String> currentItemsListModel = new DefaultListModel<>();
        JList<String> currentItemsJList = new JList<>(currentItemsListModel);
        JScrollPane itemsScrollPane = new JScrollPane(currentItemsJList);
        itemsScrollPane.setBorder(
                BorderFactory.createTitledBorder("Current Items in This Order"));

        //create a panel for adding food buttons
        JPanel itemSelectionPanel = new JPanel(new FlowLayout());
        //create buttons (display base price)
        JButton addPizzaBtn = new JButton("Add Pizza (Base: $" +
                String.format("%.2f", FoodItem.BASE_PRICE) + ")");
        JButton addPastaBtn = new JButton("Add Pasta (Base: $" +
                String.format("%.2f", FoodItem.BASE_PRICE) + ")");
        styleButton(addPizzaBtn, new Dimension(220, 30));
        styleButton(addPastaBtn, new Dimension(220, 30));
        itemSelectionPanel.add(addPizzaBtn);
        itemSelectionPanel.add(addPastaBtn);
        //set actions for each button after being clicked
        addPizzaBtn.addActionListener(event ->
        {
            Pizza pizza = configurePizzaItem();
            if (pizza != null)
            {
                currentOrder.addFoodItem(pizza);
                updateCurrentItemsDisplay(currentOrder, currentItemsListModel);
            }
        });
        addPastaBtn.addActionListener(event ->
        {
            Pasta pasta = configurePastaItem();
            if (pasta != null)
            {
                currentOrder.addFoodItem(pasta);
                updateCurrentItemsDisplay(currentOrder, currentItemsListModel);
            }
        });

        //create new button for adding order to collection
        JButton finishOrderButton = new JButton("Add Order to Cart");
        styleButton(finishOrderButton, new Dimension(150,30));
        finishOrderButton.addActionListener(event ->
        {
            //handles condition in case no food item is added
            if (currentOrder.getFoodItems().isEmpty())
            {
                JOptionPane.showMessageDialog(addItemsDialog,
                        "Order must contain at least one item.",
                        "Order Error", JOptionPane.WARNING_MESSAGE);
            } else
            {
                this.manager.addNewOrder(currentOrder);
                JOptionPane.showMessageDialog(this.parentFrame,
                        "New order successfully added!", "Order Added",
                        JOptionPane.INFORMATION_MESSAGE);
                addItemsDialog.dispose(); //close add food item dialog
            }
        });

        //create bottom panel to place 'Add Order to Cart' button
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottomPanel.add(finishOrderButton);

        //add components to 'Add Food Item dialog'
        addItemsDialog.add(itemSelectionPanel, BorderLayout.NORTH);
        addItemsDialog.add(itemsScrollPane, BorderLayout.CENTER);
        addItemsDialog.add(bottomPanel, BorderLayout.SOUTH);

        //initial call to update current items selected (empty)
        updateCurrentItemsDisplay(currentOrder, currentItemsListModel);
        addItemsDialog.setVisible(true);
    }

    /**
     * Helper method to style JButtons.
     *
     * @param button The JButton
     * @param size the intended dimension
     */
    private void styleButton(JButton button, Dimension size)
    {
        button.setPreferredSize(size);
        button.setFont(new Font("Arial", Font.BOLD, 12));
        button.setFocusPainted(false); //remove border around text when focused
    }

    /**
     * update JList that display food item currently added to an order.
     * Also shows the current subtotal, estimated discount, and total.
     *
     * @param order The Order currently being set
     * @param listModel The DefaultListModel backing the JList to be updated.
     */
    private void updateCurrentItemsDisplay(Order order,
                                           DefaultListModel<String> listModel)
    {
        listModel.clear(); //clear previous items in JList
        if (order.getFoodItems().isEmpty())
        {
            listModel.addElement("No items added yet.");
        } else
        {
            for (FoodItem item : order.getFoodItems())
            {
                // adds string representation of each food item
                listModel.addElement(item.toString());
            }
        }
        order.updateOrderDetails(); //update all cost and discount
        listModel.addElement("------------------------------------");
        listModel.addElement(String.format("Current Subtotal: $%.2f",
                order.getSubTotal()));
        listModel.addElement(String.format("Estimated Discount: $%.2f",
                order.getDiscountAmount()));
        listModel.addElement(String.format("Estimated Total: $%.2f",
                order.getFinalTotalCost()));
    }
}