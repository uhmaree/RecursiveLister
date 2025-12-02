import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.File;

public class Main extends JFrame {

    private JTextArea textArea;

    public Main() {
        super("Recursive File Lister");

        setLayout(new BorderLayout());

        JLabel title = new JLabel("Recursive File Lister", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        add(title, BorderLayout.NORTH);

        textArea = new JTextArea();
        textArea.setEditable(false);

        JScrollPane scrollPane = new JScrollPane(textArea);
        add(scrollPane, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        JButton startButton = new JButton("Start");
        JButton quitButton = new JButton("Quit");

        buttonPanel.add(startButton);
        buttonPanel.add(quitButton);

        add(buttonPanel, BorderLayout.SOUTH);

        startButton.addActionListener((ActionEvent e) -> chooseDirectory());
        quitButton.addActionListener((ActionEvent e) -> System.exit(0));

        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    private void chooseDirectory() {
        JFileChooser chooser = new JFileChooser();
        chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);

        int result = chooser.showOpenDialog(this);

        if (result == JFileChooser.APPROVE_OPTION) {
            File selectedDir = chooser.getSelectedFile();
            textArea.setText("");

            listFilesRecursive(selectedDir);
        }
    }

    private void listFilesRecursive(File dir) {
        File[] files = dir.listFiles();

        if (files == null) return;

        for (File file : files) {
            textArea.append(file.getAbsolutePath() + "\n");

            if (file.isDirectory()) {
                listFilesRecursive(file);
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Main());
    }
}
