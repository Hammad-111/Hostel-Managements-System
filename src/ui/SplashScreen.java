package src.ui;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;

/*
 * SplashScreen.java
 * Developed by: Muhammad Ali Zafar
 * 
 * Simple loading screen to make the startup feel professional.
 * Uses a thread sleep to hold the screen for a few seconds.
 */
public class SplashScreen extends JWindow {
    private int showDuration;
    
    public SplashScreen(int durationInMillis) {
        this.showDuration = durationInMillis;
    }

    public void showSplash() {
        JPanel content = new JPanel(new BorderLayout());
        content.setBackground(new Color(26, 26, 46)); // Matching Dashboard sidebar
        
        // Form the window
        int width = 500;
        int height = 300;
        Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();
        int x = (screen.width - width) / 2;
        int y = (screen.height - height) / 2;
        setBounds(x, y, width, height);
        setShape(new RoundRectangle2D.Double(0, 0, width, height, 30, 30));

        // Logo/Title
        JLabel label = new JLabel("ProHotel", SwingConstants.CENTER);
        label.setFont(new Font("Segoe UI Bold", Font.BOLD, 56)); // Bold and Impactful
        label.setForeground(new Color(233, 69, 96));
        content.add(label, BorderLayout.CENTER);

        // Progress/Subtitle
        JPanel bottom = new JPanel(new BorderLayout());
        bottom.setOpaque(false);
        bottom.setBorder(new javax.swing.border.EmptyBorder(0, 50, 40, 50));
        
        JLabel sub = new JLabel("Premium Hostel Management System", SwingConstants.CENTER);
        sub.setFont(new Font("Segoe UI Semibold", Font.PLAIN, 14));
        sub.setForeground(new Color(150, 150, 170));
        bottom.add(sub, BorderLayout.NORTH);
        
        JProgressBar pb = new JProgressBar();
        pb.setIndeterminate(true);
        pb.setBackground(new Color(15, 52, 96));
        pb.setForeground(new Color(233, 69, 96));
        pb.setBorderPainted(false);
        pb.setPreferredSize(new Dimension(0, 5));
        
        // Developer Credit with high contrast
        JLabel devCredit = new JLabel("Dev: Muhammad Ali Zafar", SwingConstants.CENTER);
        devCredit.setFont(new Font("Segoe UI Bold", Font.BOLD, 12)); 
        devCredit.setForeground(new Color(255, 215, 0)); // Gold
        devCredit.setBorder(new javax.swing.border.EmptyBorder(10, 0, 0, 0));
        
        JPanel footer = new JPanel(new BorderLayout());
        footer.setOpaque(false);
        footer.add(pb, BorderLayout.NORTH);
        footer.add(devCredit, BorderLayout.SOUTH);

        bottom.add(footer, BorderLayout.SOUTH);
        
        content.add(bottom, BorderLayout.SOUTH);

        setContentPane(content);
        // Show the window, wait, then close it
        setVisible(true);

        try {
            Thread.sleep(showDuration);
        } catch (Exception e) {
            // Just ignore any interruption
        }

        setVisible(false);
        dispose();
    }
}
