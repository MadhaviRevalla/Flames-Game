import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

public class FlamesGameStyledSound extends JFrame {

	    private JTextField nameField1, nameField2;
	    private JLabel resultLabel;

	    public FlamesGameStyledSound() {
	        setTitle("💖 FLAMES Game 💖");
	        setSize(500, 400);
	        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	        setLocationRelativeTo(null);
	        setLayout(new BorderLayout());

	        // Background panel
	        JPanel backgroundPanel = new JPanel() {
	            @Override
	            protected void paintComponent(Graphics g) {
	                super.paintComponent(g);
	                ImageIcon bgIcon = new ImageIcon("background.jpg"); // Place image in same folder
	                Image bgImage = bgIcon.getImage();
	                g.drawImage(bgImage, 0, 0, getWidth(), getHeight(), this);
	            }
	        };
	        backgroundPanel.setLayout(new GridBagLayout());

	        // Transparent form panel
	        JPanel formPanel = new JPanel(new GridLayout(6, 1, 10, 10));
	        formPanel.setBackground(new Color(255, 255, 255, 180));

	        JLabel titleLabel = new JLabel("💖 FLAMES Relationship Finder 💖", SwingConstants.CENTER);
	        titleLabel.setFont(new Font("Serif", Font.BOLD, 22));
	        titleLabel.setForeground(new Color(128, 0, 128));

	        JLabel label1 = new JLabel("Enter First Name:");
	        label1.setFont(new Font("SansSerif", Font.BOLD, 16));

	        JLabel label2 = new JLabel("Enter Second Name:");
	        label2.setFont(new Font("SansSerif", Font.BOLD, 16));

	        nameField1 = new JTextField();
	        nameField2 = new JTextField();

	        JButton calcButton = new JButton("💌 Find Relationship 💌");
	        calcButton.setFont(new Font("SansSerif", Font.BOLD, 16));
	        calcButton.setBackground(new Color(255, 105, 180));
	        calcButton.setForeground(Color.WHITE);
	        calcButton.setFocusPainted(false);
	        calcButton.addActionListener(new ActionListener() {
	            @Override
	            public void actionPerformed(ActionEvent e) {
	                calculateFlames();
	            }
	        });

	        resultLabel = new JLabel("Result: ", SwingConstants.CENTER);
	        resultLabel.setFont(new Font("Serif", Font.BOLD, 20));
	        resultLabel.setForeground(new Color(0, 102, 204));

	        formPanel.add(titleLabel);
	        formPanel.add(label1);
	        formPanel.add(nameField1);
	        formPanel.add(label2);
	        formPanel.add(nameField2);
	        formPanel.add(calcButton);

	        backgroundPanel.add(formPanel);
	        add(backgroundPanel, BorderLayout.CENTER);
	        add(resultLabel, BorderLayout.SOUTH);
	    }

	    private void calculateFlames() {
	        String name1 = nameField1.getText().trim().toLowerCase();
	        String name2 = nameField2.getText().trim().toLowerCase();

	        if (name1.isEmpty() || name2.isEmpty()) {
	            JOptionPane.showMessageDialog(this, "Please enter both names.", "Error", JOptionPane.ERROR_MESSAGE);
	            return;
	        }

	        name1 = name1.replaceAll("\\s+", "");
	        name2 = name2.replaceAll("\\s+", "");

	        boolean[] used = new boolean[name2.length()];
	        int commonCount = 0;

	        for (int i = 0; i < name1.length(); i++) {
	            char ch = name1.charAt(i);
	            for (int j = 0; j < name2.length(); j++) {
	                if (!used[j] && ch == name2.charAt(j)) {
	                    used[j] = true;
	                    commonCount++;
	                    break;
	                }
	            }
	        }

	        int remaining = (name1.length() - commonCount) + (name2.length() - commonCount);

	        String flames = "flames";
	        int index = 0;
	        while (flames.length() > 1) {
	            index = (index + remaining - 1) % flames.length();
	            flames = flames.substring(0, index) + flames.substring(index + 1);
	        }

	        String result;
	        switch (flames.charAt(0)) {
	            case 'f': result = "Friends 💛"; break;
	            case 'l': result = "Lovers ❤️"; break;
	            case 'a': result = "Attraction 💘"; break;
	            case 'm': result = "Marriage 💍"; break;
	            case 'e': result = "Enemies 💔"; break;
	            case 's': result = "Siblings 💙"; break;
	            default: result = "Unknown"; break;
	        }

	        resultLabel.setText("Result: " + result);

	        // Play sound effect
	        playSound("ding.wav"); // Place ding.wav in same folder
	    }

	    private void playSound(String soundFile) {
	        try {
	            File file = new File(soundFile);
	            AudioInputStream audioStream = AudioSystem.getAudioInputStream(file);
	            Clip clip = AudioSystem.getClip();
	            clip.open(audioStream);
	            clip.start();
	        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
	            System.out.println("Sound error: " + e.getMessage());
	        }
	    }

	    public static void main(String[] args) {
	        SwingUtilities.invokeLater(() -> {
	            FlamesGameStyledSound game = new FlamesGameStyledSound();
	            game.setVisible(true);
	        });
	    }
	


}



