package cz.osu;

public final class ClockAngles {
    private final double hourDegrees;
    private final double minuteDegrees;
    private final double secondDegrees;

    private ClockAngles(double hourDegrees, double minuteDegrees, double secondDegrees) {
        this.hourDegrees = hourDegrees;
        this.minuteDegrees = minuteDegrees;
        this.secondDegrees = secondDegrees;
    }

    public static ClockAngles forTime(int hour, int minute, int second) {
        if (hour < 0 || hour > 23) {
            throw new IllegalArgumentException("Hour must be in [0, 23]");
        }
        if (minute < 0 || minute > 59) {
            throw new IllegalArgumentException("Minute must be in [0, 59]");
        }
        if (second < 0 || second > 59) {
            throw new IllegalArgumentException("Second must be in [0, 59]");
        }

        double secondDegrees = second * 6.0;
        double minuteDegrees = (minute + second / 60.0) * 6.0;
        double hourDegrees = ((hour % 12) + minute / 60.0 + second / 3600.0) * 30.0;
        return new ClockAngles(hourDegrees, minuteDegrees, secondDegrees);
    }

    public double hourDegrees() {
        return hourDegrees;
    }

    public double minuteDegrees() {
        return minuteDegrees;
    }

    public double secondDegrees() {
        return secondDegrees;
    }
}
