package work.guigen.knowledge.swing.s02_components;

import javax.swing.*;
import javax.swing.text.DefaultEditorKit;
import javax.swing.text.JTextComponent;
import javax.swing.text.StyledEditorKit;
import javax.swing.undo.UndoManager;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.util.HashMap;

public class S02JTextTest {

    private void createAndShowGUI() {
        JFrame frame = new JFrame("Example");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//        JTextComponent component = new JTextComponent() {
//            @Override
//            public Action[] getActions() {
//                return new Action[]{new DefaultEditorKit.CutAction()};
//            }
//        };
        createActionTable(null);
        // menu bar
        JMenuBar jMenuBar = new JMenuBar();
        jMenuBar.add(createEditMenu());
        frame.setJMenuBar(jMenuBar);

        frame.pack();
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new S02JTextTest().createAndShowGUI());
    }

    private HashMap<Object, Action> actions = new HashMap<>();

    /**
     * Associating Text Actions With Menus and Buttons
     */
    private HashMap<Object, Action> createActionTable(JTextComponent textComponent) {
//        Action[] actionsArray = textComponent.getActions();
//        for (Action a : actionsArray) {
//            actions.put(a.getValue(Action.NAME), a);
//        }
        Action a = new DefaultEditorKit.CutAction();
        actions.put(a.getValue(Action.NAME), a);
        return actions;
    }

    private Action getActionByName(String name) {
        return actions.get(name);
    }

    protected JMenu createEditMenu() {
        JMenu menu = new JMenu("Edit");
        menu.add(getActionByName(DefaultEditorKit.cutAction));
        return menu;
    }

    protected JMenu createStyleMenu() {
        JMenu menu = new JMenu("Style");

        Action action = new StyledEditorKit.BoldAction();
        action.putValue(Action.NAME, "Bold");
        menu.add(action);
        return menu;
    }

    /**
     * Associating Text Actions With Key Strokes
     */
    private InputMap createKeyTable(JTextPane textPane) {
        InputMap inputMap = textPane.getInputMap();
        KeyStroke key = KeyStroke.getKeyStroke(KeyEvent.VK_B,
                Event.CTRL_MASK);
        inputMap.put(key, DefaultEditorKit.backwardAction);
        return inputMap;
    }

    protected UndoManager undo = new UndoManager();

    /**
     * Implementing Undo and Redo
     */

}
