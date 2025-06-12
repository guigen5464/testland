package work.guigen.knowledge.graphical.swing.s02_components;

import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.border.LineBorder;
import java.awt.*;

public class S01TopLevelTest {

    private static void createAndShowGUI() {
        JFrame frame = new JFrame("TopLevelTest");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel yellowLabel = new JLabel("Yellow Label...");
//        frame.getContentPane().add(yellowLabel, BorderLayout.CENTER);

        //Create a panel and add components to it.
        JPanel contentPane = new JPanel(new BorderLayout());
        contentPane.add(yellowLabel, BorderLayout.CENTER);
        Border someBorder = new LineBorder(Color.GREEN);
        contentPane.setBorder(someBorder);
        contentPane.add(new JLabel("component1"), BorderLayout.CENTER);
        contentPane.add(new JLabel("anotherComponent"), BorderLayout.PAGE_END);
        frame.setContentPane(contentPane);

        // menu bar
        JMenuBar jMenuBar = new JMenuBar();
        jMenuBar.add(new JMenu("一二三四"));
        jMenuBar.add(new JMenu("二二三四"));
        frame.setJMenuBar(jMenuBar);

        frame.pack();
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(S01TopLevelTest::createAndShowGUI);
    }

}
