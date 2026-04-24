import javax.swing.*;

public class Factory {
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) { }
        SwingUtilities.invokeLater(() -> {
            GlobalDocsFrame frame = new GlobalDocsFrame();
            frame.setVisible(true);
        });
    }
}