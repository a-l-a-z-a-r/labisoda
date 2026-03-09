package cs226_lab5;

/**
 * Represents the calculator's current state in the simple state machine.
 * <p>
 * The states describe what kind of input the calculator is currently waiting for
 * or already holds:
 * </p>
 * <ul>
 *   <li>{@code Input1} - the user is entering the first operand</li>
 *   <li>{@code OpReady} - an operator has been chosen and the calculator is waiting for the second operand</li>
 *   <li>{@code Input2} - the user is entering the second operand</li>
 *   <li>{@code HasResult} - a result has just been calculated and is shown in the display</li>
 * </ul>
 */
enum State {
    /** The first operand is being entered. */
    Input1,
    /** An operator is selected and the second operand has not been entered yet. */
    OpReady,
    /** The second operand is being entered. */
    Input2,
    /** A calculation result is currently shown. */
    HasResult
}
