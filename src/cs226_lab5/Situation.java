package cs226_lab5;

import javax.swing.JLabel;

/**
 * Stores the shared runtime data for the calculator.
 * <p>
 * Every button receives the same {@code Situation} object, which means the GUI
 * components and the state transitions all work with the same calculator state.
 * This makes the program act like a small finite-state machine.
 * </p>
 */
class Situation {
    /** The calculator's current state. */
    State state = State.Input1;

    /** The display label shown at the top of the GUI. */
    JLabel display;

    /** The first operand currently stored for a pending binary operation. */
    int leftOperand;

    /**
     * The binary operator button currently selected, or {@code null} if no
     * operator is active.
     */
    BinOpButton binaryOperator;

    /**
     * Creates a new shared situation object for the calculator.
     *
     * @param display the label used as calculator display
     */
    Situation(JLabel display) {
        this.display = display;
    }
}
