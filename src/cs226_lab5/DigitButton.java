package cs226_lab5;

/**
 * A calculator button representing one digit from 0 to 9.
 */
class DigitButton extends CalculatorButton {
    private static final long serialVersionUID = 1L;

    /** The digit handled by this button. */
    private final char digit;

    /**
     * Creates a digit button.
     *
     * @param text the button text, expected to contain one digit
     * @param situation the shared calculator situation
     */
    DigitButton(String text, Situation situation) {
        super(text, situation);
        this.digit = text.charAt(0);
    }

    /**
     * Handles a press on a digit button.
     * <p>
     * Depending on the current state, the digit is either appended to the first
     * operand, starts or continues the second operand, or begins a new calculation
     * after a shown result.
     * </p>
     */
    @Override
    void transition() {
        switch (situation.state) {
            case Input1:
                appendDigit(digit);
                break;
            case OpReady:
                resetDisplay();
                appendDigit(digit);
                situation.state = State.Input2;
                break;
            case Input2:
                appendDigit(digit);
                break;
            case HasResult:
                resetDisplay();
                appendDigit(digit);
                situation.binaryOperator = null;
                situation.leftOperand = 0;
                situation.state = State.Input1;
                break;
            default:
                break;
        }
    }
}
