
package work.guigen.knowledge.graphical.swing.s01_get_started;

import javax.swing.*;

public class ExampleTest {

    private void createAndShowGUI() {
        JFrame frame = new JFrame("Example");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);


        frame.pack();
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() ->
                new ExampleTest().createAndShowGUI());
    }


}