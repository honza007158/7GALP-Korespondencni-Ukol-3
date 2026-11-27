package cz.osu;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import javax.swing.JPanel;

public class ImagePanel extends JPanel {
    private BufferedImage image;

    public ImagePanel() {
        setOpaque(true);
        setBackground(Color.WHITE);
    }

    public void setImage(BufferedImage image) {
        this.image = image;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);
        if (image == null || getWidth() <= 0 || getHeight() <= 0) {
            return;
        }

        double scaleX = 1.0 * getWidth() / image.getWidth();
        double scaleY = 1.0 * getHeight() / image.getHeight();
        double scale = Math.min(scaleX, scaleY);
        int width = (int) (image.getWidth() * scale);
        int height = (int) (image.getHeight() * scale);
        graphics.drawImage(
                image,
                (getWidth() - width) / 2,
                (getHeight() - height) / 2,
                width,
                height,
                Color.WHITE,
                null
        );
    }
}
