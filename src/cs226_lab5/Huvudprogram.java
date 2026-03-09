package cs226_lab5;

import javax.swing.JLabel;
import javax.swing.SwingConstants;

public class Huvudprogram {

    /**
     * Program entry point.
     *
     * @param args command-line arguments that are not used in this program
     */
    public static void main(String[] args) {
        JLabel display = new JLabel("0", SwingConstants.RIGHT);
        Situation situation = new Situation(display);
        new GUI(situation);
    }
}
