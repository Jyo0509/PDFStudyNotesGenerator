import java.awt.*;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import javax.swing.*;

import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;

public class Main extends JFrame {

    private JTextArea notesArea;
    private JLabel status;
    private File selectedPDF;

    public Main() {

        setTitle("PDF Study Notes Generator");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBorder(
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        );
        mainPanel.setBackground(Color.WHITE);

        JLabel title = new JLabel(
            "PDF STUDY NOTES GENERATOR",
            JLabel.CENTER
        );

        title.setFont(new Font("Arial", Font.BOLD, 25));
        title.setForeground(new Color(35, 75, 150));

        mainPanel.add(title, BorderLayout.NORTH);

        notesArea = new JTextArea();
        notesArea.setFont(new Font("Arial", Font.PLAIN, 15));
        notesArea.setLineWrap(true);
        notesArea.setWrapStyleWord(true);
        notesArea.setEditable(false);

        JScrollPane scroll = new JScrollPane(notesArea);
        mainPanel.add(scroll, BorderLayout.CENTER);

        JPanel bottom = new JPanel(new GridLayout(2, 1, 5, 5));

        JPanel buttons = new JPanel();

        JButton browse = new JButton("Choose PDF");
        JButton generate = new JButton("Generate Notes");
        JButton save = new JButton("Save Notes");
        JButton clear = new JButton("Clear");

        buttons.add(browse);
        buttons.add(generate);
        buttons.add(save);
        buttons.add(clear);

        status = new JLabel("Please choose a PDF file.");
        status.setHorizontalAlignment(JLabel.CENTER);

        bottom.add(buttons);
        bottom.add(status);

        mainPanel.add(bottom, BorderLayout.SOUTH);

        add(mainPanel);

        browse.addActionListener(e -> choosePDF());
        generate.addActionListener(e -> generateNotes());
        save.addActionListener(e -> saveNotes());

        clear.addActionListener(e -> {
            notesArea.setText("");
            selectedPDF = null;
            status.setText("Cleared. Choose another PDF.");
        });
    }

    private void choosePDF() {

        JFileChooser chooser = new JFileChooser();
        chooser.setFileFilter(
            new javax.swing.filechooser.FileNameExtensionFilter(
                "PDF Files", "pdf"
            )
        );

        int result = chooser.showOpenDialog(this);

        if (result == JFileChooser.APPROVE_OPTION) {
            selectedPDF = chooser.getSelectedFile();
            status.setText(
                "Selected: " + selectedPDF.getName()
            );
        }
    }

    private void generateNotes() {

        if (selectedPDF == null) {
            JOptionPane.showMessageDialog(
                this, "Please choose a PDF first."
            );
            return;
        }

        try (PDDocument document =
                 Loader.loadPDF(selectedPDF)) {

            PDFTextStripper stripper = new PDFTextStripper();
            String text = stripper.getText(document);

            StringBuilder notes = new StringBuilder();

            notes.append("MY STUDY NOTES\n\n");
            notes.append("File: ")
                 .append(selectedPDF.getName())
                 .append("\n\n");

            String[] lines = text.split("\\R");

            for (String line : lines) {
                line = line.trim();

                if (line.length() > 0) {
                    notes.append("- ")
                         .append(line)
                         .append("\n");
                }
            }

            notesArea.setText(notes.toString());

            status.setText("Study notes generated successfully!");

        } catch (IOException ex) {
            JOptionPane.showMessageDialog(
                this,
                "Unable to read PDF: " + ex.getMessage()
            );
        }
    }

    private void saveNotes() {

        if (notesArea.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(
                this, "Please generate notes first."
            );
            return;
        }

        JFileChooser chooser = new JFileChooser();
        chooser.setSelectedFile(new File("StudyNotes.txt"));

        if (chooser.showSaveDialog(this) ==
                JFileChooser.APPROVE_OPTION) {

            File output = chooser.getSelectedFile();

            try {
                Files.writeString(
                    output.toPath(),
                    notesArea.getText(),
                    StandardCharsets.UTF_8
                );

                status.setText("Notes saved successfully!");

                JOptionPane.showMessageDialog(
                    this, "Your notes have been saved!"
                );

            } catch (IOException ex) {
                JOptionPane.showMessageDialog(
                    this, "Error saving notes: " + ex.getMessage()
                );
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new Main().setVisible(true);
        });
    }
}