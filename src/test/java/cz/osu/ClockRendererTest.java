package cz.osu;

import java.awt.Color;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import javax.imageio.ImageIO;

public class ClockRendererTest {
    private static final int IMAGE_SIZE = 750;
    private static final int CENTER = IMAGE_SIZE / 2;

    private ClockRendererTest() {
    }

    public static void main(String[] args) throws IOException {
        testAnglesForRequiredTime();
        testMinuteAndHourHandsMoveSmoothly();
        testInvalidTimeValues();
        testCenteredRotationAndCompositionOrder();
        System.out.println("ClockRendererTest passed");
    }

    private static void testAnglesForRequiredTime() {
        ClockAngles angles = ClockAngles.forTime(8, 18, 35);

        checkClose(angles.secondDegrees(), 210.0, "Second hand angle");
        checkClose(angles.minuteDegrees(), 111.5, "Minute hand angle");
        checkClose(angles.hourDegrees(), 249.29166666666666, "Hour hand angle");
    }

    private static void testMinuteAndHourHandsMoveSmoothly() {
        ClockAngles before = ClockAngles.forTime(8, 18, 34);
        ClockAngles after = ClockAngles.forTime(8, 18, 35);

        checkClose(after.secondDegrees() - before.secondDegrees(), 6.0, "Second movement");
        checkClose(after.minuteDegrees() - before.minuteDegrees(), 0.1, "Minute movement");
        checkClose(after.hourDegrees() - before.hourDegrees(), 1.0 / 120.0, "Hour movement");
    }

    private static void testInvalidTimeValues() {
        expectIllegalArgument(() -> ClockAngles.forTime(-1, 0, 0));
        expectIllegalArgument(() -> ClockAngles.forTime(24, 0, 0));
        expectIllegalArgument(() -> ClockAngles.forTime(0, -1, 0));
        expectIllegalArgument(() -> ClockAngles.forTime(0, 60, 0));
        expectIllegalArgument(() -> ClockAngles.forTime(0, 0, -1));
        expectIllegalArgument(() -> ClockAngles.forTime(0, 0, 60));
    }

    private static void testCenteredRotationAndCompositionOrder() throws IOException {
        Path imageDirectory = Files.createTempDirectory("clock-renderer-test");
        try {
            writeMarkerImage(imageDirectory.resolve("cifernik.png"), Color.YELLOW, false);
            writeMarkerImage(imageDirectory.resolve("hodinovka.png"), Color.RED, true);
            writeMarkerImage(imageDirectory.resolve("minutovka.png"), Color.GREEN, true);
            writeMarkerImage(imageDirectory.resolve("sekundovka.png"), Color.BLUE, true);

            BufferedImage rendered = new ClockRenderer(imageDirectory)
                    .render(ClockAngles.forTime(8, 18, 35));

            check(rendered.getWidth() == IMAGE_SIZE && rendered.getHeight() == IMAGE_SIZE,
                    "Rendered image dimensions match the source images");
            check(rendered.getRGB(10, 10) == Color.WHITE.getRGB(),
                    "Transparent source background composites onto white");
            check(rendered.getRGB(0, 0) == Color.YELLOW.getRGB(),
                    "The dial is composited onto the background");
            check(rendered.getRGB(CENTER, CENTER) == Color.BLUE.getRGB(),
                    "The second hand is rendered above the other hands");
            checkContainsColorNear(rendered, 258, 419, Color.RED, "Hour hand rotated clockwise");
            checkContainsColorNear(rendered, 491, 421, Color.GREEN, "Minute hand rotated clockwise");
            checkContainsColorNear(rendered, 312, 483, Color.BLUE, "Second hand rotated clockwise");
        } finally {
            try (var files = Files.list(imageDirectory)) {
                for (Path file : files.toList()) {
                    Files.deleteIfExists(file);
                }
            }
            Files.deleteIfExists(imageDirectory);
        }
    }

    private static void writeMarkerImage(Path path, Color color, boolean addCenterMarker)
            throws IOException {
        BufferedImage image = new BufferedImage(
                IMAGE_SIZE,
                IMAGE_SIZE,
                BufferedImage.TYPE_INT_ARGB
        );
        if (path.getFileName().toString().equals("cifernik.png")) {
            image.setRGB(0, 0, color.getRGB());
        } else {
            for (int x = CENTER - 3; x <= CENTER + 3; x++) {
                for (int y = CENTER - 128; y <= CENTER - 122; y++) {
                    image.setRGB(x, y, color.getRGB());
                }
            }
            if (addCenterMarker) {
                for (int x = CENTER - 2; x <= CENTER + 2; x++) {
                    for (int y = CENTER - 2; y <= CENTER + 2; y++) {
                        image.setRGB(x, y, color.getRGB());
                    }
                }
            }
        }
        ImageIO.write(image, "png", path.toFile());
    }

    private static void checkContainsColorNear(
            BufferedImage image,
            int x,
            int y,
            Color color,
            String message
    ) {
        for (int candidateX = x - 3; candidateX <= x + 3; candidateX++) {
            for (int candidateY = y - 3; candidateY <= y + 3; candidateY++) {
                if (image.getRGB(candidateX, candidateY) == color.getRGB()) {
                    return;
                }
            }
        }
        throw new AssertionError(message);
    }

    private static void checkClose(double actual, double expected, String message) {
        if (Math.abs(actual - expected) > 1e-10) {
            throw new AssertionError(message + ": expected " + expected + ", got " + actual);
        }
    }

    private static void expectIllegalArgument(Runnable action) {
        try {
            action.run();
        } catch (IllegalArgumentException expected) {
            return;
        }
        throw new AssertionError("Expected IllegalArgumentException");
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
