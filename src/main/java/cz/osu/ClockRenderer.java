package cz.osu;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.nio.file.Path;
import java.util.Objects;
import javax.imageio.ImageIO;

public final class ClockRenderer {
    private final Path imageDirectory;

    public ClockRenderer(Path imageDirectory) {
        this.imageDirectory = Objects.requireNonNull(imageDirectory);
    }

    public BufferedImage render(ClockAngles angles) throws IOException {
        Objects.requireNonNull(angles);

        BufferedImage dial = readImage("cifernik.png");
        BufferedImage hourHand = readImage("hodinovka.png");
        BufferedImage minuteHand = readImage("minutovka.png");
        BufferedImage secondHand = readImage("sekundovka.png");
        validateImageDimensions(dial, hourHand, "hodinovka.png");
        validateImageDimensions(dial, minuteHand, "minutovka.png");
        validateImageDimensions(dial, secondHand, "sekundovka.png");

        BufferedImage clockImage = new BufferedImage(
                dial.getWidth(),
                dial.getHeight(),
                BufferedImage.TYPE_INT_ARGB
        );
        Graphics2D graphics = clockImage.createGraphics();
        try {
            graphics.setColor(Color.WHITE);
            graphics.fillRect(0, 0, clockImage.getWidth(), clockImage.getHeight());
            graphics.setRenderingHint(
                    RenderingHints.KEY_INTERPOLATION,
                    RenderingHints.VALUE_INTERPOLATION_BILINEAR
            );
            graphics.drawImage(dial, 0, 0, null);
            drawRotated(graphics, hourHand, angles.hourDegrees());
            drawRotated(graphics, minuteHand, angles.minuteDegrees());
            drawRotated(graphics, secondHand, angles.secondDegrees());
        } finally {
            graphics.dispose();
        }
        return clockImage;
    }

    private BufferedImage readImage(String fileName) throws IOException {
        Path imagePath = imageDirectory.resolve(fileName);
        BufferedImage image = ImageIO.read(imagePath.toFile());
        if (image == null) {
            throw new IOException("Unsupported or unreadable image: " + imagePath);
        }
        return image;
    }

    private void validateImageDimensions(BufferedImage dial, BufferedImage hand, String fileName)
            throws IOException {
        if (dial.getWidth() != hand.getWidth() || dial.getHeight() != hand.getHeight()) {
            throw new IOException("Image dimensions do not match for " + fileName);
        }
    }

    private void drawRotated(Graphics2D graphics, BufferedImage hand, double degrees) {
        AffineTransform originalTransform = graphics.getTransform();
        double centerX = hand.getWidth() / 2.0;
        double centerY = hand.getHeight() / 2.0;
        try {
            graphics.rotate(Math.toRadians(degrees), centerX, centerY);
            graphics.drawImage(hand, 0, 0, null);
        } finally {
            graphics.setTransform(originalTransform);
        }
    }
}
