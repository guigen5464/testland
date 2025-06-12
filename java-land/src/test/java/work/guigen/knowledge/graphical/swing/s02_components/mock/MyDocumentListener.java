package work.guigen.knowledge.graphical.swing.s02_components.mock;

import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.text.Document;

public class MyDocumentListener implements DocumentListener {
    public void insertUpdate(DocumentEvent e) {
        displayEditInfo(e);
    }

    public void removeUpdate(DocumentEvent e) {
        displayEditInfo(e);
    }

    public void changedUpdate(DocumentEvent e) {
        displayEditInfo(e);
    }

    private void displayEditInfo(DocumentEvent e) {
        Document document = e.getDocument();
        int changeLength = e.getLength();
        String changeLog = e.getType().toString() + ": "
                + changeLength + " character"
                + ((changeLength == 1) ? ". " : "s. ")
                + " Text length = " + document.getLength()
                + "." + newline;
        System.out.println(changeLog);
    }

    public static String newline = "\r\n";

} 