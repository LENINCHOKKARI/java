import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Launcher application - lets user choose between Desktop GUI or Web version
 */
public class StudentSystemLauncher extends JFrame {
    
    public StudentSystemLauncher() {
        initializeLauncher();
    }
    
    private void initializeLauncher() {
        setTitle("🎓 Student Management System - Launcher");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        
        // Create main panel
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
        mainPanel.setBackground(new Color(240, 248, 255));
        
        // Title
        JLabel titleLabel = new JLabel("🎓 Student Management System");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        titleLabel.setForeground(new Color(70, 130, 180));
        
        JLabel subtitleLabel = new JLabel("Choose Your Interface");
        subtitleLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        subtitleLabel.setForeground(new Color(100, 100, 100));
        
        // Buttons panel
        JPanel buttonsPanel = new JPanel(new GridLayout(2, 1, 10, 10));
        buttonsPanel.setOpaque(false);
        buttonsPanel.setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));
        
        // Desktop GUI button
        JButton desktopButton = createStyledButton(
            "🖥️ Desktop Application", 
            "Launch the desktop GUI version with windows and forms",
            new Color(76, 175, 80)
        );
        
        // Web browser button
        JButton webButton = createStyledButton(
            "🌐 Web Browser Version", 
            "Start web server and open in your browser",
            new Color(33, 150, 243)
        );
        
        // Button actions
        desktopButton.addActionListener(e -> launchDesktopVersion());
        webButton.addActionListener(e -> launchWebVersion());
        
        buttonsPanel.add(desktopButton);
        buttonsPanel.add(webButton);
        
        // Info panel
        JPanel infoPanel = new JPanel();
        infoPanel.setLayout(new BoxLayout(infoPanel, BoxLayout.Y_AXIS));
        infoPanel.setOpaque(false);
        infoPanel.setBorder(BorderFactory.createTitledBorder("Features"));
        
        String[] features = {
            "✅ Add, Update, Delete Students",
            "✅ Search and Filter Functionality", 
            "✅ Real-time Statistics",
            "✅ Data Persistence",
            "✅ Grade Management",
            "✅ Course Tracking"
        };
        
        for (String feature : features) {
            JLabel featureLabel = new JLabel(feature);
            featureLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            featureLabel.setBorder(BorderFactory.createEmptyBorder(2, 0, 2, 0));
            infoPanel.add(featureLabel);
        }
        
        // Add components to main panel
        mainPanel.add(titleLabel);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        mainPanel.add(subtitleLabel);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        mainPanel.add(buttonsPanel);
        mainPanel.add(infoPanel);
        
        add(mainPanel, BorderLayout.CENTER);
        
        // Window properties
        setSize(500, 600);
        setLocationRelativeTo(null);
        setResizable(false);
        setVisible(true);
    }
    
    private JButton createStyledButton(String text, String tooltip, Color color) {
        JButton button = new JButton("<html><center>" + text + "</center></html>");
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createRaisedBorderBorder());
        button.setPreferredSize(new Dimension(300, 60));
        button.setToolTipText(tooltip);
        
        // Hover effect
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(color.brighter());
            }
            
            @Override
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(color);
            }
        });
        
        return button;
    }
    
    private void launchDesktopVersion() {
        int choice = JOptionPane.showConfirmDialog(
            this,
            "Launch Desktop GUI version?\\nThis will open the desktop application.",
            "Confirm Launch",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE
        );
        
        if (choice == JOptionPane.YES_OPTION) {
            // Hide launcher
            setVisible(false);
            
            // Launch desktop GUI
            SwingUtilities.invokeLater(() -> {
                try {
                    new StudentGUI();
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(
                        null,
                        "Error launching desktop version: " + e.getMessage(),
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                    );
                    setVisible(true); // Show launcher again
                }
            });
        }
    }
    
    private void launchWebVersion() {
        int choice = JOptionPane.showConfirmDialog(
            this,
            "Launch Web Server version?\\nThis will start a web server on port 8080.",
            "Confirm Launch",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE
        );
        
        if (choice == JOptionPane.YES_OPTION) {
            try {
                // Start web server in background thread
                Thread serverThread = new Thread(() -> {
                    try {
                        StudentWebServer server = new StudentWebServer();
                        server.start();
                    } catch (Exception e) {
                        SwingUtilities.invokeLater(() -> {
                            JOptionPane.showMessageDialog(
                                this,
                                "Error starting web server: " + e.getMessage(),
                                "Error",
                                JOptionPane.ERROR_MESSAGE
                            );
                        });
                    }
                });
                serverThread.setDaemon(true);
                serverThread.start();
                
                // Show success message
                JOptionPane.showMessageDialog(
                    this,
                    """
                    🌐 Web Server Started Successfully!
                    
                    📱 Open your browser and go to:
                    http://localhost:8080
                    
                    🛑 Close this launcher to stop the server.
                    """,
                    "Web Server Started",
                    JOptionPane.INFORMATION_MESSAGE
                );
                
                // Try to open browser automatically
                try {
                    Desktop.getDesktop().browse(java.net.URI.create("http://localhost:8080"));
                } catch (Exception e) {
                    // Browser opening failed, but server is still running
                }
                
            } catch (Exception e) {
                JOptionPane.showMessageDialog(
                    this,
                    "Error starting web server: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
                );
            }
        }
    }
    
    public static void main(String[] args) {
        // Set look and feel
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeel());
        } catch (Exception e) {
            // Use default look and feel
        }
        
        SwingUtilities.invokeLater(() -> new StudentSystemLauncher());
    }
}