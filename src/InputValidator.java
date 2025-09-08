import javax.swing.*;
import java.awt.*;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import java.util.regex.Pattern;

/**
 * Utility class separated for modularization purposes
 * to obtain user typed-based input (name, contact, address)
 * Single responsibility: handle input validation, creating text fields
 * with placeholder for the Takeaway Application driver class
 *
 * @author Ong Kok Rhui
 * @version 2.3
 */
public class InputValidator
{

    // placeholder text constants
    public static final String NAME_PLACEHOLDER = "e.g., Vincent Crimson";
    public static final String CONTACT_PLACEHOLDER = "e.g., 60123456789";
    public static final String ADDRESS_PLACEHOLDER =
            "e.g., 123 Main Street, Subang Jaya";
    private static final Color PLACEHOLDER_COLOR = Color.GRAY;
    private static final Color INPUT_COLOR = Color.BLACK;

    /**
     * private constructor to prevent instantiation of this utility class.
     * there are no default and non-default constructors for this class
     */
    private InputValidator()
    {
        // This class is not meant to be instantiated.
    }

    //no getters and setters are set to its fields as they are
    //publicly accessible constants
    //private colors are used internally only and not meant to be
    //accessed or modified externally

    /**
     * creates a JTextField with placeholder text.
     * placeholder text is gray color and disappears when the field focused,
     * placeholder reappears if the field is empty and loses focus.
     *
     * @param placeholder text to display as placeholder.
     * @return the created JTextField which has placeholder behavior.
     */
    public static JTextField createPlaceholderTextField(String placeholder)
    {
        JTextField textField = new JTextField(20); // width 20 columns
        textField.setText(placeholder);
        textField.setForeground(PLACEHOLDER_COLOR);
        //overrides in-built focus listener method
        //to show and hide placeholder depend on focus gained
        textField.addFocusListener(new FocusListener()
        {
            @Override
            public void focusGained(FocusEvent e)
            {
                if (textField.getText().equals(placeholder))
                {
                    textField.setText("");
                    textField.setForeground(INPUT_COLOR);
                }
            }

            @Override
            public void focusLost(FocusEvent e)
            {
                if (textField.getText().isEmpty())
                {
                    textField.setForeground(PLACEHOLDER_COLOR);
                    textField.setText(placeholder);
                }
            }
        });
        return textField;
    }

    /**
     * display dialog to get validated input from the user.
     * uses a loop to re-prompt if validation fails until validation is successful
     * or user cancels mid-attempt
     *
     * @param parent parent component of the dialog (usually the main frame).
     * @param message message to show to the user.
     * @param title title of the input dialog.
     * @param placeholder placeholder text for the input field.
     * @param validationPattern A regex Pattern for input validation.
     * @param errorMessage error message if regex validation fails.
     * @param minLength minimum required input length
     * @param maxLength maximum allowed input length (-1 for no max limit).
     * @return The validation result in String, or null if user cancels
     */
    public static String getValidatedCustomerInput(Component parent, String message,
                                                   String title, String placeholder, Pattern validationPattern,
                                                   String errorMessage, int minLength, int maxLength)
    {
        // create panel to hold label and text field for the input
        JPanel panel = new JPanel(new BorderLayout(5, 5));
        JLabel label = new JLabel(message);
        JTextField textField = createPlaceholderTextField(placeholder);
        panel.add(label, BorderLayout.NORTH);
        panel.add(textField, BorderLayout.CENTER);

        //loops until a valid input is received or user cancels
        while (true)
        {
            // shows confirm dialog with custom (in built) panel
            int result = JOptionPane.showConfirmDialog(parent, panel, title,
                    JOptionPane.OK_CANCEL_OPTION,
                    JOptionPane.PLAIN_MESSAGE);
            if (result == JOptionPane.OK_OPTION)
            { //user pressed OK
                String inputText = textField.getText();
                //treated as empty input if placeholder text detected
                if (inputText.equals(placeholder))
                {
                    inputText = "";
                }

                boolean isValid = true;
                String currentErrorMessage = "";

                //carry out validation checks
                if (inputText.length() < minLength)
                { //min length check
                    isValid = false;
                    currentErrorMessage = "Input must be at least " +
                            minLength + " characters long.";
                } else if (maxLength != -1 && inputText.length() > maxLength)
                {
                    isValid = false;
                    currentErrorMessage = "Input must be no more than " +
                            maxLength + " characters long.";
                    //regex validation pattern match check
                } else if (validationPattern != null &&
                        !validationPattern.matcher(inputText).matches())
                {
                    isValid = false;
                    currentErrorMessage = errorMessage;
                }

                //all checks passed, return valid input
                if (isValid)
                {
                    return inputText;
                    //not valid, displays error message
                } else
                {
                    JOptionPane.showMessageDialog(parent, currentErrorMessage,
                            "Input Error", JOptionPane.ERROR_MESSAGE);
                    //clear previous input or empty value
                    if (textField.getText().isEmpty() ||
                            !textField.getText().equals(placeholder))
                    {
                        textField.setForeground(PLACEHOLDER_COLOR);
                        textField.setText(placeholder);
                    }
                }
            } else
            {
                return null; // User cancelled
            }
        }
    }
}