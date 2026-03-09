package cs226_lab5;

import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JPanel;

/**
 * Graphical user interface for the calculator.
 * <p>
 * The GUI creates the main window, formats the display, builds the keypad,
 * and connects every button to the shared {@link Situation} object.
 * </p>
 */
public class GUI extends JFrame {
    private static final long serialVersionUID = 1L;

    /** Font size used for the display label. */
    private static final int DISPLAY_FONT_SIZE = 30;

    /** Border thickness around the display. */
    private static final int DISPLAY_BORDER_THICKNESS = 2;

    /** Background color used for the display. */
    private static final Color DISPLAY_BACKGROUND = Color.WHITE;

    /** Number of rows in the keypad grid. */
    private static final int GRID_ROWS = 4;

    /** Number of columns in the keypad grid. */
    private static final int GRID_COLS = 4;

    /** Horizontal spacing between buttons. */
    private static final int H_GAP = 5;

    /** Vertical spacing between buttons. */
    private static final int V_GAP = 5;

    /**
     * Creates the calculator GUI.
     *
     * @param situation the shared calculator situation used by all buttons
     */
    public GUI(Situation situation) {

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel canvas = new JPanel(new GridBagLayout());
        GridBagConstraints constraints = new GridBagConstraints();

        situation.display.setOpaque(true);
        situation.display.setBackground(DISPLAY_BACKGROUND);
        situation.display.setFont(new Font("Arial", Font.BOLD, DISPLAY_FONT_SIZE));
        situation.display.setBorder(BorderFactory.createLineBorder(Color.BLACK, DISPLAY_BORDER_THICKNESS));

        JPanel keyPad = new JPanel(new GridLayout(GRID_ROWS, GRID_COLS, H_GAP, V_GAP));
        addButtons(keyPad, situation);

        constraints.gridx = 0;
        constraints.gridy = 0;
        constraints.fill = GridBagConstraints.HORIZONTAL;
        constraints.weightx = 1.0;
        constraints.weighty = 0.0;
        constraints.insets = new java.awt.Insets(10, 10, 10, 10);
        canvas.add(situation.display, constraints);

        constraints.gridy = 1;
        constraints.fill = GridBagConstraints.BOTH;
        constraints.weighty = 1.0;
        canvas.add(keyPad, constraints);

        setContentPane(canvas);
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    /**
     * Adds all calculator buttons to the keypad in the required order.
     *
     * @param keyPad the panel that will contain the buttons
     * @param situation the shared calculator situation
     */
    private void addButtons(JPanel keyPad, Situation situation) {
        keyPad.add(new DigitButton("7", situation));
        keyPad.add(new DigitButton("8", situation));
        keyPad.add(new DigitButton("9", situation));
        keyPad.add(new BinOpButton("/", situation, (a, b) -> a / b));

        keyPad.add(new DigitButton("4", situation));
        keyPad.add(new DigitButton("5", situation));
        keyPad.add(new DigitButton("6", situation));
        keyPad.add(new BinOpButton("*", situation, (a, b) -> a * b));

        keyPad.add(new DigitButton("1", situation));
        keyPad.add(new DigitButton("2", situation));
        keyPad.add(new DigitButton("3", situation));
        keyPad.add(new BinOpButton("-", situation, (a, b) -> a - b));

        keyPad.add(new DigitButton("0", situation));
        keyPad.add(new EqualsButton(situation));
        keyPad.add(new CancelButton(situation));
        keyPad.add(new BinOpButton("+", situation, (a, b) -> a + b));
    }
}
