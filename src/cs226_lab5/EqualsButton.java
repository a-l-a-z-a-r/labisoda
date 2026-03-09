package cs226_lab5;

/**
 * A calculator button that evaluates the current binary expression.
 */
class EqualsButton extends CalculatorButton {
    private static final long serialVersionUID = 1L;

    /**
     * Creates an equals button.
     *
     * @param situation the shared calculator situation
     */
    EqualsButton(Situation situation) {
        super("=", situation);
    }

    /**
     * Handles a press onthe equals button.
     * <p>
     * A result is only calculated when the second operand is being entered.
     * </p>
     */
    @Override
    void transition() {
        switch (situation.state) {
            case Input1:
            case OpReady:
            case HasResult:
                break;
            case Input2:
                int result = situation.binaryOperator.getOperator()
                        .applyAsInt(situation.leftOperand, displayValue());
                situation.display.setText(String.valueOf(result));
                situation.binaryOperator.turnOff();
                situation.binaryOperator = null;
                situation.leftOperand = result;
                situation.state = State.HasResult;
                break;
            default:
                break;
        }
    }
}
