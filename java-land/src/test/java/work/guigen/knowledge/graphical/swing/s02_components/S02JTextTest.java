package work.guigen.knowledge.graphical.swing.s02_components;

import work.guigen.knowledge.graphical.swing.s02_components.mock.DocumentSizeFilter;
import work.guigen.knowledge.graphical.swing.s02_components.mock.MyDocumentListener;

import javax.swing.*;
import javax.swing.text.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;

public class S02JTextTest {

    private void createAndShowGUI() {
        JFrame frame = new JFrame("Example");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // menu bar
        JMenuBar jMenuBar = new JMenuBar();
        jMenuBar.add(createEditMenu());
        jMenuBar.add(createStyleMenu());
        frame.setJMenuBar(jMenuBar);
        // 快捷键测试
        // text pane
        JTextPane textPane = new JTextPane();
        textPane.setCaretPosition(0);
        textPane.setMargin(new Insets(5, 5, 5, 5));
        createKeyTable(textPane);
        frame.getContentPane().add(textPane, BorderLayout.NORTH);

        // 撤销和复原
        JMenu menu = new JMenu("Edit2");
        //Undo and redo are actions of our own creation
        UndoAction undoAction = new UndoAction("Undo");
        menu.add(undoAction);
        RedoAction redoAction = new RedoAction("Redo");
        menu.add(redoAction);
        jMenuBar.add(menu);

        // 分割线
        frame.getContentPane().add(new JButton("分隔button"), BorderLayout.CENTER);

        // document filter
        textPane2 = new JTextPane();
        StyledDocument styledDoc = textPane2.getStyledDocument();
        if (styledDoc instanceof AbstractDocument) {
            doc = (AbstractDocument) styledDoc;
            doc.setDocumentFilter(new DocumentSizeFilter(MAX_CHARACTERS));
        }
        // document listener
        doc.addDocumentListener(new MyDocumentListener());

        frame.getContentPane().add(textPane2, BorderLayout.SOUTH);

        frame.pack();
        frame.setVisible(true);
    }

    static final int MAX_CHARACTERS = 15;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new S02JTextTest().createAndShowGUI());
    }

    protected JMenu createEditMenu() {
        JMenu menu = new JMenu("Edit");
//        menu.add(getActionByName(DefaultEditorKit.cutAction));
        menu.add(DefaultEditorKit.cutAction);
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
    private void createKeyTable(JTextPane textPane) {
        InputMap inputMap = textPane.getInputMap();
        KeyStroke key = KeyStroke.getKeyStroke(KeyEvent.VK_B,
                InputEvent.CTRL_DOWN_MASK);
        // 在这个text面板输完字后，按住Ctrl和B键，光标指针会后退。
        inputMap.put(key, DefaultEditorKit.backwardAction);
    }

    static class RedoAction extends TextAction {
        public RedoAction(String name) {
            super(name);
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            System.out.println("Hello, Redo this");
        }
    }

    static class UndoAction extends TextAction {
        public UndoAction(String name) {
            super(name);
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            System.out.println("Hello, Undo this");
        }
    }

    //Where member variables are declared:
    JTextPane textPane2;
    AbstractDocument doc;

}
