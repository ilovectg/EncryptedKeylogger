import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

/**
 * Main entry point for the Encrypted Keylogger application
 */
public class KeyloggerMain {
    private static final String DEFAULT_KEY = "MySecureKey123456"; // 18 bytes - will be padded to 32
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> showMainMenu());
    }
    
    private static void showMainMenu() {
        JFrame menuFrame = new JFrame("🔐 Encrypted Keylogger - Main Menu");
        menuFrame.setSize(450, 350);
        menuFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        menuFrame.setLocationRelativeTo(null);
        menuFrame.setLayout(new BorderLayout(15, 15));
        
        // Header Panel
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(51, 102, 153));
        headerPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
        JLabel headerLabel = new JLabel("🔐 Encrypted Keylogger Suite");
        headerLabel.setForeground(Color.WHITE);
        headerLabel.setFont(new Font("Arial", Font.BOLD, 18));
        headerPanel.add(headerLabel);
        
        // Options Panel
        JPanel optionsPanel = new JPanel(new GridLayout(4, 1, 10, 10));
        optionsPanel.setBorder(new EmptyBorder(30, 50, 30, 50));
        optionsPanel.setBackground(Color.WHITE);
        
        // Start Keylogger Button
        JButton keyloggerButton = createMenuButton("▶ Start Keylogger", new Color(76, 175, 80));
        keyloggerButton.addActionListener(e -> {
            String encryptionKey = showKeyDialog();
            if (encryptionKey != null) {
                menuFrame.dispose();
                new EncryptedKeyLogger(encryptionKey);
            }
        });
        
        // View Decrypted Logs Button
        JButton decryptorButton = createMenuButton("🔓 View Decrypted Logs", new Color(156, 39, 176));
        decryptorButton.addActionListener(e -> {
            String encryptionKey = showKeyDialog();
            if (encryptionKey != null) {
                try {
                    EncryptionUtils encryption = new EncryptionUtils(encryptionKey);
                    new DecryptorGUI(encryption);
                } catch (IllegalArgumentException ex) {
                    JOptionPane.showMessageDialog(menuFrame, 
                        "Invalid key: " + ex.getMessage(), 
                        "Error", 
                        JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        
        // Settings Button
        JButton settingsButton = createMenuButton("⚙ Settings & Info", new Color(33, 150, 243));
        settingsButton.addActionListener(e -> showSettingsDialog(menuFrame));
        
        // Exit Button
        JButton exitButton = createMenuButton("✕ Exit", new Color(244, 67, 54));
        exitButton.addActionListener(e -> System.exit(0));
        
        optionsPanel.add(keyloggerButton);
        optionsPanel.add(decryptorButton);
        optionsPanel.add(settingsButton);
        optionsPanel.add(exitButton);
        
        // Footer Panel
        JPanel footerPanel = new JPanel();
        footerPanel.setBackground(new Color(240, 240, 240));
        footerPanel.setBorder(new EmptyBorder(10, 10, 10, 10));
        JLabel footerLabel = new JLabel("Secure Keystroke Logging with AES-256 Encryption");
        footerLabel.setFont(new Font("Arial", Font.ITALIC, 10));
        footerLabel.setForeground(new Color(100, 100, 100));
        footerPanel.add(footerLabel);
        
        // Add components
        menuFrame.add(headerPanel, BorderLayout.NORTH);
        menuFrame.add(optionsPanel, BorderLayout.CENTER);
        menuFrame.add(footerPanel, BorderLayout.SOUTH);
        
        menuFrame.setVisible(true);
    }
    
    private static JButton createMenuButton(String text, Color backgroundColor) {
        JButton button = new JButton(text);
        button.setBackground(backgroundColor);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 13));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(300, 50));
        return button;
    }
    
    private static String showKeyDialog() {
        JPanel panel = new JPanel(new GridLayout(3, 1, 10, 10));
        panel.setBorder(new EmptyBorder(15, 15, 15, 15));
        
        JLabel infoLabel = new JLabel("<html>Enter encryption key (16, 24, or 32 characters):<br>Default: MySecureKey123456</html>");
        JPasswordField keyField = new JPasswordField(20);
        keyField.setText(DEFAULT_KEY);
        
        panel.add(infoLabel);
        panel.add(keyField);
        
        int result = JOptionPane.showConfirmDialog(null, panel, "Encryption Key", 
            JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        
        if (result == JOptionPane.OK_OPTION) {
            String key = new String(keyField.getPassword());
            if (key.isEmpty()) {
                return DEFAULT_KEY;
            }
            
            if (key.length() != 16 && key.length() != 24 && key.length() != 32) {
                JOptionPane.showMessageDialog(null, 
                    "Key must be 16, 24, or 32 characters long!\nYou entered: " + key.length() + " characters", 
                    "Invalid Key Length", 
                    JOptionPane.ERROR_MESSAGE);
                return showKeyDialog();
            }
            
            return key;
        }
        
        return null;
    }
    
    private static void showSettingsDialog(JFrame parent) {
        JDialog dialog = new JDialog(parent, "Settings & Information", true);
        dialog.setSize(500, 400);
        dialog.setLocationRelativeTo(parent);
        dialog.setLayout(new BorderLayout(10, 10));
        
        JTextArea infoArea = new JTextArea();
        infoArea.setEditable(false);
        infoArea.setLineWrap(true);
        infoArea.setWrapStyleWord(true);
        infoArea.setFont(new Font("Arial", Font.PLAIN, 11));
        infoArea.setText(
            "=== ENCRYPTED KEYLOGGER SUITE ===\n\n" +
            "FEATURES:\n" +
            "• Real-time keystroke capture with AES-256 encryption\n" +
            "• IV (Initialization Vector) support for enhanced security\n" +
            "• Start/Stop logging controls\n" +
            "• Export to CSV and TXT formats\n" +
            "• View and decrypt captured keystrokes\n" +
            "• Automatic backup of cleared logs\n" +
            "• Timestamped log entries\n\n" +
            
            "SECURITY NOTES:\n" +
            "• Uses AES/CBC/PKCS5Padding encryption algorithm\n" +
            "• Supports 128-bit, 192-bit, and 256-bit keys\n" +
            "• Each keystroke encrypted with random IV\n" +
            "• Base64 encoding for safe storage\n\n" +
            
            "KEY REQUIREMENTS:\n" +
            "• Key must be exactly 16, 24, or 32 characters long\n" +
            "• Default key: MySecureKey123456\n" +
            "• Same key required for both encryption and decryption\n\n" +
            
            "FILE LOCATIONS:\n" +
            "• Log file: encrypted_keystrokes.log\n" +
            "• Backups: backups/ folder\n" +
            "• Exports: keystrokes_export.csv / .txt\n"
        );
        
        JScrollPane scrollPane = new JScrollPane(infoArea);
        JButton closeButton = new JButton("Close");
        closeButton.addActionListener(e -> dialog.dispose());
        
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(closeButton);
        
        dialog.add(scrollPane, BorderLayout.CENTER);
        dialog.add(buttonPanel, BorderLayout.SOUTH);
        
        dialog.setVisible(true);
    }
}
