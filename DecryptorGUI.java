import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.datatransfer.StringSelection;
import java.io.*;

/**
 * GUI for viewing and managing decrypted logs
 */
public class DecryptorGUI extends JFrame {
    private JTextArea decryptedArea;
    private JLabel countLabel;
    
    public DecryptorGUI(EncryptionUtils encryption) {
        initializeUI();
        loadAndDisplayLogs(encryption);
    }
    
    private void initializeUI() {
        setTitle("🔓 Decrypted Keystrokes Viewer");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
        
        // Title Panel
        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(new Color(156, 39, 176));
        JLabel titleLabel = new JLabel("Decrypted Keystrokes");
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 14));
        titlePanel.add(titleLabel);
        titlePanel.setBorder(new EmptyBorder(10, 10, 10, 10));
        
        // Text Area
        decryptedArea = new JTextArea();
        decryptedArea.setFont(new Font("Courier New", Font.PLAIN, 11));
        decryptedArea.setEditable(false);
        decryptedArea.setLineWrap(true);
        decryptedArea.setWrapStyleWord(true);
        decryptedArea.setText("Loading decrypted logs...");
        JScrollPane scrollPane = new JScrollPane(decryptedArea);
        
        // Control Panel
        JPanel controlPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        controlPanel.setBackground(new Color(245, 245, 245));
        
        JButton copyButton = new JButton("📋 Copy All");
        JButton saveButton = new JButton("💾 Save");
        JButton closeButton = new JButton("✕ Close");
        
        copyButton.addActionListener(e -> copyToClipboard());
        saveButton.addActionListener(e -> saveDecryptedLogs());
        closeButton.addActionListener(e -> dispose());
        
        controlPanel.add(copyButton);
        controlPanel.add(saveButton);
        controlPanel.add(closeButton);
        
        // Status Panel
        JPanel statusPanel = new JPanel(new BorderLayout());
        statusPanel.setBackground(new Color(245, 245, 245));
        statusPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
        
        countLabel = new JLabel("Total Keystrokes: 0");
        countLabel.setFont(new Font("Arial", Font.BOLD, 11));
        statusPanel.add(countLabel, BorderLayout.WEST);
        
        // Add components
        add(titlePanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(controlPanel, BorderLayout.PAGE_END);
        add(statusPanel, BorderLayout.SOUTH);
        
        setVisible(true);
    }
    
    private void loadAndDisplayLogs(EncryptionUtils encryption) {
        File logFile = new File("encrypted_keystrokes.log");
        
        if (!logFile.exists()) {
            decryptedArea.setText("No log file found. Start the keylogger first.");
            countLabel.setText("Total Keystrokes: 0");
            return;
        }
        
        StringBuilder decryptedText = new StringBuilder();
        int count = 0;
        
        try (BufferedReader reader = new BufferedReader(new FileReader(logFile))) {
            String line;
            decryptedText.append("=== DECRYPTED KEYSTROKES ===\n\n");
            
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(" \\| ", 2);
                if (parts.length == 2) {
                    String timestamp = parts[0];
                    String encryptedKey = parts[1];
                    
                    try {
                        String decrypted = encryption.decrypt(encryptedKey);
                        decryptedText.append("[").append(timestamp).append("] ").append(decrypted).append("\n");
                        count++;
                    } catch (RuntimeException e) {
                        decryptedText.append("[").append(timestamp).append("] [DECRYPTION ERROR]\n");
                    }
                }
            }
            
            if (count == 0) {
                decryptedText.append("No keystrokes recorded yet.");
            }
        } catch (IOException e) {
            decryptedText.append("Error reading log file: ").append(e.getMessage());
        }
        
        decryptedArea.setText(decryptedText.toString());
        countLabel.setText("Total Keystrokes: " + count);
    }
    
    private void copyToClipboard() {
        String text = decryptedArea.getText();
        StringSelection selection = new StringSelection(text);
        java.awt.Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection, null);
        JOptionPane.showMessageDialog(this, "Copied to clipboard!", "Success", JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void saveDecryptedLogs() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setSelectedFile(new File("decrypted_logs.txt"));
        
        int result = fileChooser.showSaveDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            File file = fileChooser.getSelectedFile();
            try (FileWriter writer = new FileWriter(file)) {
                writer.write(decryptedArea.getText());
                JOptionPane.showMessageDialog(this, "Saved to " + file.getAbsolutePath(), "Success", JOptionPane.INFORMATION_MESSAGE);
            } catch (IOException e) {
                JOptionPane.showMessageDialog(this, "Save failed: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
