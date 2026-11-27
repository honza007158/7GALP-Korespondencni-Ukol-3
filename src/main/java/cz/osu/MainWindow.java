package cz.osu;

import java.awt.Dimension;
import java.awt.image.BufferedImage;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class MainWindow extends JPanel {
    private static final int IMAGE_SIZE = 750;

    public MainWindow(BufferedImage clockImage) {
        initialize(clockImage);
    }

    private void initialize(BufferedImage clockImage) {
        setLayout(null);
        setPreferredSize(new Dimension(770, 800));

        JLabel timeLabel = new JLabel("Analog clock - 08:18:35");
        timeLabel.setBounds(10, 5, 250, 30);
        add(timeLabel);

        ImagePanel imagePanel = new ImagePanel();
        imagePanel.setBounds(10, 40, IMAGE_SIZE, IMAGE_SIZE);
        imagePanel.setImage(clockImage);
        add(imagePanel);

        JFrame frame = new JFrame("Analog Clock");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().add(this);
        frame.pack();
        frame.setResizable(false);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
