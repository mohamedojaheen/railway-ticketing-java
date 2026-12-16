import javax.swing.*;
import java.awt.*;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

class PopupFrame extends JFrame {
    private JTextArea textArea;
    private ByteArrayOutputStream outputStream;
    public PopupFrame(String title) {
        super(title);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(400, 300);

        textArea = new JTextArea();
        textArea.setEditable(false);

        JScrollPane scrollPane = new JScrollPane(textArea);
        getContentPane().add(scrollPane, BorderLayout.CENTER);

        outputStream = new ByteArrayOutputStream();
        PrintStream printStream = new PrintStream(outputStream);
        System.setOut(printStream);
    }
    public void captureOutput() {
        String output = outputStream.toString();
        textArea.append(output);
        textArea.setCaretPosition(textArea.getDocument().getLength());
    }
}
