package cs226_lab5;

import java.util.function.IntBinaryOperator;

/**
 * A calculator button representing a binary operator such as
 * addition, subtraction, multiplication, or division.
 */
class BinOpButton extends CalculatorButton {
    private static final long serialVersionUID = 1L;

    /** The integer operation performed by this button. */
    private final IntBinaryOperator operator;

    /**
     * Creates a binary operator button.
     *
     * @param text the text shown on the button
     * @param situation the shared calculator situation
     * @param operator the operation to apply when equals is pressed
     */
    BinOpButton(String text, Situation situation, IntBinaryOperator operator) {
        super(text, situation);
        this.operator = operator;
    }

    /**
     * Returns the operator stored in this button.
     *
     * @return the button's binary operator
     */
    IntBinaryOperator getOperator() {
        return operator;
    }

    /**
     * Handles a press on a binary operator button.
     * <p>
     * The method stores the left operand, activates the chosen operator,
     * and updates the calculator state depending on what the user has done so far.
     * </p>
     */
    @Override
    void transition() {
        switch (situation.state) {
            case Input1:
                situation.leftOperand = displayValue();
                situation.binaryOperator = this;
                turnOn();
                situation.state = State.OpReady;
                break;
            case OpReady:
                situation.binaryOperator.turnOff();
                situation.binaryOperator = this;
                turnOn();
                break;
            case Input2:
                break;
            case HasResult:
                situation.leftOperand = displayValue();
                situation.binaryOperator = this;
                turnOn();
                situation.state = State.OpReady;
                break;
            default:
                break;
        }
    }
}
