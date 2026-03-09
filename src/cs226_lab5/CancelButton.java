package cs226_lab5;

/**
 * A calculator button that clears the current calculation and resets the state.
 */
class CancelButton extends CalculatorButton {
    private static final long serialVersionUID = 1L;

    /**
     * Creates a cancel button.
     *
     * @param situation the shared calculator situation
     */
    CancelButton(Situation situation) {
        super("C", situation);
    }

    /**
     * Handles a press on the cancel button by resetting the calculator.
     */
    @Override
    void transition() {
        switch (situation.state) {
            case Input1:
            case OpReady:
            case Input2:
            case HasResult:
                if (situation.binaryOperator != null) {
                    situation.binaryOperator.turnOff();
                }
                situation.binaryOperator = null;
                situation.leftOperand = 0;
                resetDisplay();
                situation.state = State.Input1;
                break;
            default:
                break;
        }
    }
}
