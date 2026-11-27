package cz.osu;

import java.awt.GraphicsEnvironment;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.nio.file.Path;
import javax.imageio.ImageIO;
import javax.swing.SwingUtilities;

public class Main {
    private static final int CLOCK_HOUR = 8;
    private static final int CLOCK_MINUTE = 18;
    private static final int CLOCK_SECOND = 35;

    public static void main(String[] args) throws IOException {
        ClockAngles angles = ClockAngles.forTime(CLOCK_HOUR, CLOCK_MINUTE, CLOCK_SECOND);
        BufferedImage clockImage = new ClockRenderer(Path.of("imgs_hodiny")).render(angles);
        Path outputPath = Path.of("hodiny_081835.png");
        if (!ImageIO.write(clockImage, "png", outputPath.toFile())) {
            throw new IOException("No PNG writer is available");
        }
        System.out.println("Saved clock image to " + outputPath.toAbsolutePath());

        if (!GraphicsEnvironment.isHeadless()) {
            SwingUtilities.invokeLater(() -> new MainWindow(clockImage));
        }
    }
}
