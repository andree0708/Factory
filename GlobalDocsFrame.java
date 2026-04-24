import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

class GlobalDocsFrame extends JFrame {
    private final DefaultListModel<String> listModel = new DefaultListModel<>();
    private final JList<String> fileList = new JList<>(listModel);
    private final JTextArea logArea = new JTextArea(12, 50);
    private final JComboBox<Country> countryCombo = new JComboBox<>(Country.values());
    private final JComboBox<DocumentType> typeCombo = new JComboBox<>(DocumentType.values());
    private final JLabel statusLabel = new JLabel("Agregue archivos y seleccione país y tipo de documento.");

    GlobalDocsFrame() {
        setTitle("GlobalDocs Solutions - Procesamiento de documentos");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(620, 560);
        setLocationRelativeTo(null);

        JPanel main = new JPanel(new BorderLayout(10, 10));
        main.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        main.setBackground(new Color(248, 250, 252));

        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        top.setBackground(main.getBackground());
        top.add(new JLabel("País:"));
        top.add(countryCombo);
        top.add(new JLabel("Tipo de documento:"));
        typeCombo.setPreferredSize(new Dimension(220, 25));
        top.add(typeCombo);
        top.add(statusLabel);
        main.add(top, BorderLayout.NORTH);

        JPanel center = new JPanel(new BorderLayout(8, 8));
        center.setBackground(main.getBackground());
        center.add(new JLabel("Archivos en el lote:"), BorderLayout.NORTH);
        fileList.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
        center.add(new JScrollPane(fileList), BorderLayout.CENTER);

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 6));
        buttons.setBackground(main.getBackground());
        JButton addBtn = new JButton("Agregar archivos");
        JButton removeBtn = new JButton("Quitar selección");
        JButton processBtn = new JButton("Procesar lote");
        addBtn.addActionListener(e -> addFiles());
        removeBtn.addActionListener(e -> removeSelected());
        processBtn.addActionListener(e -> processBatch());
        buttons.add(addBtn);
        buttons.add(removeBtn);
        buttons.add(processBtn);
        center.add(buttons, BorderLayout.SOUTH);
        main.add(center, BorderLayout.CENTER);

        JPanel logPanel = new JPanel(new BorderLayout(6, 6));
        logPanel.setBackground(main.getBackground());
        logPanel.add(new JLabel("Log de procesamiento (éxitos y errores):"), BorderLayout.NORTH);
        logArea.setEditable(false);
        logArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 11));
        logPanel.add(new JScrollPane(logArea), BorderLayout.CENTER);
        main.add(logPanel, BorderLayout.SOUTH);

        add(main);
    }

    private void addFiles() {
        JFileChooser fc = new JFileChooser();
        fc.setMultiSelectionEnabled(true);
        if (fc.showOpenDialog(this) != JFileChooser.APPROVE_OPTION) return;
        File[] files = fc.getSelectedFiles();
        for (File f : files) {
            if (f.isFile() && FormatHelper.isAllowedFormat(f.getPath()))
                listModel.addElement(f.getAbsolutePath());
            else if (f.isFile())
                JOptionPane.showMessageDialog(this, "Formato no soportado: " + f.getName() + ". Use: pdf, doc, docx, md, csv, txt, xlsx.");
        }
        statusLabel.setText("Archivos en lote: " + listModel.getSize());
    }

    private void removeSelected() {
        int[] indices = fileList.getSelectedIndices();
        for (int i = indices.length - 1; i >= 0; i--)
            listModel.remove(indices[i]);
    }

    private void processBatch() {
        if (listModel.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Agregue al menos un archivo al lote.");
            return;
        }
        Country country = (Country) countryCombo.getSelectedItem();
        DocumentType type = (DocumentType) typeCombo.getSelectedItem();

        List<DocumentInfo> docs = new ArrayList<>();
        for (int i = 0; i < listModel.getSize(); i++) {
            String path = listModel.get(i);
            docs.add(new DocumentInfo(path, FormatHelper.getFormatFromPath(path), type, country));
        }

        BatchProcessor batch = new BatchProcessor();
        batch.processBatch(docs);

        StringBuilder sb = new StringBuilder();
        for (String line : batch.getLogLines())
            sb.append(line).append("\n");
        if (!batch.getErrorLog().isEmpty()) {
            sb.append("\n--- Errores para revisión ---\n");
            for (String err : batch.getErrorLog())
                sb.append(err).append("\n");
        }
        logArea.setText(sb.toString());
    }
}