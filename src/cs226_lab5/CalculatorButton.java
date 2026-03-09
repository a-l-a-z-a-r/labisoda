package cs226_lab5;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JLabel;

/**
 * Abstract superclass for all calculator buttons.
 * <p>
 * This class contains functionality shared by all buttons, such as appearance,
 * access to the shared {@link Situation}, a common {@link ActionListener}, and
 * utility methods for handling the display and button highlighting.
 * </p>
 */
abstract class CalculatorButton extends JButton {
    private static final long serialVersionUID = 1L;

    /** Standard side length of each calculator button. */
    private static final int BUTTON_SIDE = 72;

    /** Font size used on the calculator buttons. */
    private static final int BUTTON_FONT_SIZE = 22;

    /** Standard button color when not selected. */
    private static final Color BUTTON_GRAY = Color.LIGHT_GRAY;

    /** Button color used to show the currently selected operator. */
    private static final Color BUTTON_RED = Color.RED;

    /**
     * Shared listener used by all calculator buttons.
     * <p>
     * When a button is pressed, the listener delegates to the button's
     * {@link #transition()} method.
     * </p>
     */
    private static final ActionListener LISTENER = new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            ((CalculatorButton) e.getSource()).transition();
        }
    };

    /** Shared calculator data used by all buttons. */
    protected final Situation situation;
    /**
     * Creates a calculator button with shared formatting and behavior.
     *
     * @param text the text shown on the button
     * @param situation the shared calculator situation
     */
    CalculatorButton(String text, Situation situation) {
        super(text);
        this.situation = situation;
        setColor(BUTTON_GRAY);
        setPreferredSize(new Dimension(BUTTON_SIDE, BUTTON_SIDE));
        setFont(new Font("Arial", Font.BOLD, BUTTON_FONT_SIZE));
        addActionListener(LISTENER);
    }

    /**
     * Performs the state transition associated with pressing this button.
     */
    abstract void transition();

    /**
     * Sets the button background color and ensures it is painted visibly.
     *
     * @param color the color to apply
     */
    protected void setColor(Color color) {
        setBackground(color);
        setOpaque(true);
        setBorderPainted(true);
    }

    /**
     * Marks the button as selected.
     */
    protected void turnOn() {
        setColor(BUTTON_RED);
    }

    /**
     * Marks the button as unselected.
     */
    protected void turnOff() {
        setColor(BUTTON_GRAY);
    }

    /**
     * Resets the display to zero.
     */
    protected void resetDisplay() {
        situation.display.setText("0");
    }

    /**
     * Reads the current integer value from the display.
     *
     * @return the display value interpreted as an integer
     */
    protected int displayValue() {
        return Integer.parseInt(situation.display.getText());
    }

    /**
     * Appends a digit to the display text.
     * <p>
     * If the display currently shows {@code 0}, the digit replaces it.
     * Otherwise, the digit is appended to the existing text.
     * </p>
     *
     * @param digit the digit character to append
     */
    protected void appendDigit(char digit) {
        JLabel display = situation.display;
        String text = display.getText();
        if ("0".equals(text)) {
            display.setText(String.valueOf(digit));
        } else {
            display.setText(text + digit);
        }
    }
    /**
     * Returns the button text.
     *
     * @return the text shown on the button
     */
    @Override
    public String toString() {
        return getText();
    }
}
