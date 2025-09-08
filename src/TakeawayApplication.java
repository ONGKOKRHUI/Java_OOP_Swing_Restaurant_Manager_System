import javax.swing.*; // get Swing components (JFrame, JButton, JTextArea, etc)
import javax.swing.border.EmptyBorder;  // add padding
// get AWT classes (LayoutManagers like BorderLayout, Color, Font, Dimension)
import java.awt.*;

/**
 * Main driver application class for Takeaway Order Management System.
 * Single responsibility: manage the main application window (GUI)
 * and high-level controls (add order, deliver order, view discount, exit)
 * ##display order button will refresh the order display (already displayed)##
 *
 * @author Ong Kok Rhui
 * @version 2.8
 */
public class TakeawayApplication
{
    private final RestaurantManager manager;

    private JFrame mainFrame;  //main window of app
    private JPanel mainPanel; //panel to switch between order, welcome message
    private JTextArea ordersTextArea;   //text area for list of current order

    /**
     * default constructor for TakeawayApplication.
     * initialises a RestaurantManager instance
     * and calls prepareGUI() to set up GUI
     * then calls showWelcomeMessage ()
     */
    public TakeawayApplication()
    {
        this.manager = new RestaurantManager();
        prepareGUI();
        showWelcomeMessage();
    }

    //because TakeawayApplication is an application class
    //no need external data to be passed when it is created
    //therefore it does not have a parameterized constructor
    //no setters and getters to its fields
    //because this will break the logic of the controller class
    //and cause data integrity issues

    /**
     * handles addition of a new order by giving the task to the
     * OrderCreationManager, then refresh the main display.
     */
    private void handleAddOrderAction()
    {
        showOrdersView();
        OrderCreationManager orderManager =
                new OrderCreationManager(this.mainFrame, this.manager);
        orderManager.processNewOrder();
        refreshOrderDisplay();
    }

    /**
     * Handles the order delivery task
     * after checking a current order (undelivered) exist
     * remove the oldest order from the RestaurantManager, update the display,
     * and shows confirmation message that contain delivered order details.
     */
    private void handleDeliverOrderAction()
    {
        if (!this.manager.hasOrders())
        {
            JOptionPane.showMessageDialog(this.mainFrame,
                    "No orders in the queue to deliver.", "Queue Empty",
                    JOptionPane.INFORMATION_MESSAGE);
            return; //exits (no order)
        }
        //undelivered order exist: delivers next order
        Order deliveredOrder = this.manager.deliverNextOrder();
        refreshOrderDisplay();
        showWelcomeMessage();
        //display a pane with message (details of delivered order)
        JOptionPane.showMessageDialog(this.mainFrame,
                "Delivered Order:\n" + deliveredOrder.toString(),
                "Order Delivered", JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * Main method to kick-start the application.
     * entry point to the program
     * creates GUI by calling TakeAwayApplication()
     * after successfully set Look and Feel
     *
     * @param args Command line argument.
     */
    public static void main(String[] args)
    {
        // schedule the creation of GUI to after running a runnable lambda
        SwingUtilities.invokeLater(() -> {
            // try to set Look and Feel based on current OS to look native
            try
            {
                UIManager.setLookAndFeel(
                        UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e)
            {
                System.err.println("Couldn't set system look and feel.");
            }
            // create instance of application and GUI
            new TakeawayApplication();
        });
    }

    /**
     * Set up the GUI components and layout.
     */
    private void prepareGUI()
    {
        // set up the main frame window
        this.mainFrame = new JFrame("Vincent's Restaurant and Food Delivery!");
        this.mainFrame.setSize(800, 600);
        this.mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.mainFrame.setLocationRelativeTo(null); //centre

        // sets main panel using card layout
        this.mainPanel = new JPanel(new CardLayout());

        // sets the welcome label (first card)
        JLabel welcomeLabel = new JLabel(
                "<html><div style='text-align: center;'>Welcome to<br>" +
                        "Vincent's Restaurant<br> and Food 🍕🍝 Delivery!</div></html>",
                SwingConstants.CENTER
        );
        welcomeLabel.setFont(new Font("Times New Roman", Font.BOLD, 48));
        welcomeLabel.setForeground(new Color(0, 100, 200));
        //adding the welcome label to main panel
        this.mainPanel.add(welcomeLabel, "WELCOME");

        // sets the order display area (second card)
        this.ordersTextArea = new JTextArea();
        this.ordersTextArea.setEditable(false); //make it read-only to users
        this.ordersTextArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        this.ordersTextArea.setMargin(new Insets(10,10,10,10)); //add padding

        // enable scrolling at order text area
        JScrollPane scrollPane = new JScrollPane(this.ordersTextArea);
        this.mainPanel.add(scrollPane, "ORDERS");
        this.mainFrame.add(this.mainPanel, BorderLayout.CENTER);

        // set the control panel to place action buttons
        JPanel controlPanel = new JPanel();
        //arrange buttons in a row with gaps
        controlPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 10));
        controlPanel.setBorder(new EmptyBorder(10, 0, 10, 0)); //add padding

        // create buttons for user menu
        JButton addOrderButton = new JButton("Add New Order");
        JButton deliverOrderButton = new JButton("Deliver Order");
        //Order is already displayed, this button refreshes the displayed order
        JButton displayOrderButton = new JButton("Display Order");
        JButton viewDiscountsButton = new JButton("View Discounts");
        JButton exitButton = new JButton("Exit Program");
        //styling the buttons
        Dimension buttonSize = new Dimension(125, 40);
        styleButton(addOrderButton, buttonSize);
        styleButton(deliverOrderButton, buttonSize);
        styleButton(displayOrderButton, buttonSize);
        styleButton(viewDiscountsButton, buttonSize);
        styleButton(exitButton, buttonSize);
        //set action for each button after being clicked (using lambda)
        addOrderButton.addActionListener(event -> handleAddOrderAction());
        deliverOrderButton.addActionListener(event -> handleDeliverOrderAction());
        displayOrderButton.addActionListener(event -> refreshOrderDisplay());
        viewDiscountsButton.addActionListener(event -> showDiscountsInfo());
        exitButton.addActionListener(event -> System.exit(0));
        //add buttons to control panel
        controlPanel.add(addOrderButton);
        controlPanel.add(deliverOrderButton);
        controlPanel.add(displayOrderButton);
        controlPanel.add(viewDiscountsButton);
        controlPanel.add(exitButton);
        //add control panel to the bottom border of main frame
        this.mainFrame.add(controlPanel, BorderLayout.SOUTH);
        this.mainFrame.setVisible(true);
    }

    /**
     * refresh the text area that displays the list of current orders.
     * if undelivered orders exist, it shows the "ORDERS" card
     * else calls showWelcomeMessage().
     */
    private void refreshOrderDisplay()
    {
        if (this.manager.hasOrders())
        {
            this.ordersTextArea.setText(this.manager.getFormattedAllOrders());
            this.ordersTextArea.setCaretPosition(0);
            CardLayout cl = (CardLayout) (this.mainPanel.getLayout());
            cl.show(this.mainPanel, "ORDERS");
        } else
        {
            showWelcomeMessage();
        }
    }

    /**
     * simply displays a dialog show information about available discounts.
     * discount rules are hardcoded here for display purposes to the user
     * defined as final constants in the Order class for calculation.
     */
    private void showDiscountsInfo()
    {
        // use HTML formatted string for better presentation in Pane
        String discountMessage = "<html><body>" +
                "<h2>Available Discounts Today! 💸:</h2>" +
                "<ul>" +
                "<li><b>Pizza Power 🍕:</b> Order a pizza with more than " +
                Order.PIZZA_TOPPING_THRESHOLD + " toppings and get " +
                (Order.PIZZA_TOPPING_DISCOUNT_PERCENTAGE * 100) +
                "% off that pizza!</li>" +
                "<li><b>Marinara Special 🍝:</b> Order any Pasta with Marinara " +
                "topping and get " +
                (Order.MARINARA_PASTA_DISCOUNT_PERCENTAGE * 100) +
                "% off that pasta!</li>" +
                "<li><b>Big Spender Bonus 💵:</b> If your order subtotal is " +
                "over $" + String.format("%.2f", Order.ORDER_COST_THRESHOLD) +
                ", get an additional " +
                (Order.ORDER_COST_DISCOUNT_PERCENTAGE * 100) +
                "% off the subtotal!</li>" +
                "</ul>" +
                "<p><i>Discounts are applied automatically " +
                "when you finalize your order. ✅</i></p>" +
                "</body></html>";

        JOptionPane.showMessageDialog(this.mainFrame, discountMessage,
                "Current Discounts", JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * Switch main panel to show the orders list 'card'.
     * and refresh the orders list.
     */
    private void showOrdersView()
    {
        CardLayout cl = (CardLayout) (this.mainPanel.getLayout());
        cl.show(this.mainPanel, "ORDERS");
        refreshOrderDisplay();
    }

    /**
     * Show welcome message if no orders exist
     * else show the order.
     */
    private void showWelcomeMessage()
    {
        CardLayout cl = (CardLayout) (this.mainPanel.getLayout());
        if (this.manager.hasOrders())
        {
            cl.show(this.mainPanel, "ORDERS");
            refreshOrderDisplay();
        } else
        {
            cl.show(this.mainPanel, "WELCOME");
        }
    }

    /**
     * helper method to style JButtons.
     * @param button The JButton
     * @param size the intended dimension
     */
    private void styleButton(JButton button, Dimension size)
    {
        button.setPreferredSize(size);
        button.setFont(new Font("Arial", Font.BOLD, 12));
        button.setFocusPainted(false); //remove border around text when focused
    }
}