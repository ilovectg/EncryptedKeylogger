import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Enhanced Encrypted Keylogger with improved UI and features
 */
public class EncryptedKeyLogger extends JFrame implements KeyListener {
    private JTextArea textArea;
    private JLabel statusLabel;
    private JLabel keystrokeCountLabel;
    private JButton startButton, stopButton, clearButton, exportButton, decryptorButton;
    private boolean isLogging = false;
    private int keystrokeCount = 0;
    private EncryptionUtils encryption;
    
    public EncryptedKeyLogger(String encryptionKey) {
        // Initialize encryption
        try {
            encryption = new EncryptionUtils(encryptionKey);
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, "Invalid key: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            System.exit(1);
        }
        
        initializeUI();
        loadKeystrokeCount();
    }
    
    private void initializeUI() {
        setTitle("🔐 Encrypted Keylogger - Enhanced");
        setSize(600, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
        
        // Title Panel
        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(new Color(51, 102, 153));
        JLabel titleLabel = new JLabel("Encrypted Keylogger - Real-time Keystroke Capture");
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 14));
        titlePanel.add(titleLabel);
        titlePanel.setBorder(new EmptyBorder(10, 10, 10, 10));
        
        // Control Panel
        JPanel controlPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 5));
        controlPanel.setBackground(new Color(240, 240, 240));
        
        startButton = createButton("▶ Start", new Color(76, 175, 80));
        stopButton = createButton("⏹ Stop", new Color(244, 67, 54));
        stopButton.setEnabled(false);
        clearButton = createButton("🗑 Clear", new Color(255, 152, 0));
        exportButton = createButton("📁 Export", new Color(33, 150, 243));
        decryptorButton = createButton("🔓 View", new Color(156, 39, 176));
        
        startButton.addActionListener(e -> startLogging());
        stopButton.addActionListener(e -> stopLogging());
        clearButton.addActionListener(e -> clearLog());
        exportButton.addActionListener(e -> showExportOptions());
        decryptorButton.addActionListener(e -> viewDecryptedLogs());
        
        controlPanel.add(startButton);
        controlPanel.add(stopButton);
        controlPanel.add(clearButton);
        controlPanel.add(exportButton);
        controlPanel.add(decryptorButton);
        
        // Text Area
        textArea = new JTextArea();
        textArea.setFont(new Font("Courier New", Font.PLAIN, 12));
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        textArea.setText("Click 'Start' to begin capturing keystrokes...");
        JScrollPane scrollPane = new JScrollPane(textArea);
        
        // Status Panel
        JPanel statusPanel = new JPanel(new BorderLayout(5, 5));
        statusPanel.setBackground(new Color(245, 245, 245));
        statusPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
        
        statusLabel = new JLabel("Status: Ready");
        statusLabel.setFont(new Font("Arial", Font.PLAIN, 11));
        statusLabel.setForeground(new Color(76, 175, 80));
        
        keystrokeCountLabel = new JLabel("Keystrokes: 0");
        keystrokeCountLabel.setFont(new Font("Arial", Font.BOLD, 11));
        keystrokeCountLabel.setForeground(new Color(51, 102, 153));
        
        JLabel timeLabel = new JLabel("Time: " + getCurrentTime());
        timeLabel.setFont(new Font("Arial", Font.PLAIN, 11));
        
        statusPanel.add(statusLabel, BorderLayout.WEST);
        statusPanel.add(keystrokeCountLabel, BorderLayout.CENTER);
        statusPanel.add(timeLabel, BorderLayout.EAST);
        
        // Add components
        add(titlePanel, BorderLayout.NORTH);
        add(controlPanel, BorderLayout.PAGE_START);
        add(scrollPane, BorderLayout.CENTER);
        add(statusPanel, BorderLayout.SOUTH);
        
        setVisible(true);
    }
    
    private JButton createButton(String text, Color backgroundColor) {
        JButton button = new JButton(text);
        button.setBackground(backgroundColor);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 11));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        return button;
    }
    
    private void startLogging() {
        isLogging = true;
        keystrokeCount = 0;
        startButton.setEnabled(false);
        stopButton.setEnabled(true);
        clearButton.setEnabled(false);
        exportButton.setEnabled(false);
        
        textArea.setText("");
        textArea.addKeyListener(this);
        textArea.requestFocus();
        updateStatus("Logging...", new Color(76, 175, 80));
        statusLabel.setText("Status: Logging Active");
    }
    
    private void stopLogging() {
        isLogging = false;
        textArea.removeKeyListener(this);
        startButton.setEnabled(true);
        stopButton.setEnabled(false);
        clearButton.setEnabled(true);
        exportButton.setEnabled(true);
        updateStatus("Stopped", new Color(244, 67, 54));
        statusLabel.setText("Status: Stopped");
    }
    
    private void clearLog() {
        int response = JOptionPane.showConfirmDialog(this, 
            "Clear all logs? This action cannot be undone.", 
            "Confirm Clear", 
            JOptionPane.YES_NO_OPTION);
        
        if (response == JOptionPane.YES_OPTION) {
            try {
                LogManager.clearLog();
                keystrokeCount = 0;
                textArea.setText("Logs cleared successfully!");
                keystrokeCountLabel.setText("Keystrokes: 0");
                JOptionPane.showMessageDialog(this, "Logs cleared and backed up.", "Success", JOptionPane.INFORMATION_MESSAGE);
            } catch (IOException e) {
                JOptionPane.showMessageDialog(this, "Error clearing logs: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void showExportOptions() {
        String[] options = {"Export to CSV", "Export to TXT", "Cancel"};
        int choice = JOptionPane.showOptionDialog(this,
            "Select export format:",
            "Export Logs",
            JOptionPane.DEFAULT_OPTION,
            JOptionPane.QUESTION_MESSAGE,
            null,
            options,
            options[0]);
        
        try {
            if (choice == 0) {
                LogManager.exportToCSV(encryption);
                JOptionPane.showMessageDialog(this, "Exported to keystrokes_export.csv", "Success", JOptionPane.INFORMATION_MESSAGE);
            } else if (choice == 1) {
                LogManager.exportToTXT(encryption);
                JOptionPane.showMessageDialog(this, "Exported to keystrokes_export.txt", "Success", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Export failed: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void viewDecryptedLogs() {
        new DecryptorGUI(encryption);
    }
    
    @Override
    public void keyPressed(KeyEvent e) {
        if (isLogging) {
            try {
                String keyText = KeyEvent.getKeyText(e.getKeyCode());
                String encrypted = encryption.encrypt(keyText);
                LogManager.logKeystroke(encrypted);
                
                keystrokeCount++;
                keystrokeCountLabel.setText("Keystrokes: " + keystrokeCount);
                
                // Always display typed text
                textArea.append(keyText + " ");
            } catch (Exception ex) {
                System.err.println("Logging error: " + ex.getMessage());
            }
        }
    }
    
    @Override public void keyReleased(KeyEvent e) {}
    @Override public void keyTyped(KeyEvent e) {}
    
    private void updateStatus(String status, Color color) {
        statusLabel.setText("Status: " + status);
        statusLabel.setForeground(color);
    }
    
    private String getCurrentTime() {
        return new SimpleDateFormat("HH:mm:ss").format(new Date());
    }
    
    private void loadKeystrokeCount() {
        try {
            keystrokeCount = LogManager.getKeystrokeCount();
            keystrokeCountLabel.setText("Keystrokes: " + keystrokeCount);
        } catch (IOException e) {
            System.err.println("Error loading keystroke count: " + e.getMessage());
        }
    }
    
    @Override
    protected void processWindowEvent(WindowEvent e) {
        super.processWindowEvent(e);
        if (e.getID() == WindowEvent.WINDOW_CLOSING && isLogging) {
            stopLogging();
        }
    }
}
