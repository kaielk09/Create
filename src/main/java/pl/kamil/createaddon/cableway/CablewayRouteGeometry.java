package pl.kamil.createaddon.cableway;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Immutable geometry for a cableway route.
 *
 * <p>Points are world-space coordinates. Each pair of adjacent points forms a
 * span. A small parabolic drop is applied to each span to make the cable look
 * tensioned instead of perfectly straight. The same sampler can be used for
 * cable rendering and cabin positioning so both follow exactly the same path.</p>
 */
public final class CablewayRouteGeometry {
    private static final int LENGTH_SAMPLES_PER_SPAN = 32;

    public record Point(double x, double y, double z) {
        public Point {
            if (!Double.isFinite(x) || !Double.isFinite(y) || !Double.isFinite(z)) {
                throw new IllegalArgumentException("Route coordinates must be finite");
            }
        }

        public Point add(Point other) {
            return new Point(x + other.x, y + other.y, z + other.z);
        }

        public Point subtract(Point other) {
            return new Point(x - other.x, y - other.y, z - other.z);
        }

        public Point scale(double factor) {
            return new Point(x * factor, y * factor, z * factor);
        }

        public double length() {
            return Math.sqrt(x * x + y * y + z * z);
        }

        public Point normalize() {
            double length = length();
            return length < 1.0E-9 ? new Point(0, 0, 0) : scale(1.0 / length);
        }

        public static Point lerp(Point from, Point to, double amount) {
            double t = clamp(amount, 0, 1);
            return from.add(to.subtract(from).scale(t));
        }
    }

    private final List<Point> nodes;
    private final double sag;
    private final double length;

    public CablewayRouteGeometry(List<Point> nodes, double sag) {
        Objects.requireNonNull(nodes, "nodes");
        if (nodes.size() < 2) {
            throw new IllegalArgumentException("A cableway route needs at least two points");
        }
        if (!Double.isFinite(sag) || sag < 0 || sag > 16) {
            throw new IllegalArgumentException("Sag must be between 0 and 16 blocks");
        }

        List<Point> copy = new ArrayList<>(nodes.size());
        for (Point point : nodes) {
            copy.add(Objects.requireNonNull(point, "route point"));
        }
        for (int i = 1; i < copy.size(); i++) {
            if (copy.get(i).subtract(copy.get(i - 1)).length() < 0.01) {
                throw new IllegalArgumentException("Adjacent route points are too close");
            }
        }

        this.nodes = List.copyOf(copy);
        this.sag = sag;
        this.length = calculateLength();
        if (!Double.isFinite(length) || length < 0.01) {
            throw new IllegalArgumentException("Route length is too small");
        }
    }

    public List<Point> nodes() {
        return nodes;
    }

    public double sag() {
        return sag;
    }

    public double length() {
        return length;
    }

    /** Samples the route using normalized progress in the inclusive range 0..1. */
    public Point pointAt(double progress) {
        double target = clamp(progress, 0, 1) * length;
        double travelled = 0;

        for (int span = 0; span < nodes.size() - 1; span++) {
            double spanLength = spanLength(span);
            if (target <= travelled + spanLength || span == nodes.size() - 2) {
                double local = spanLength < 1.0E-9 ? 0 : (target - travelled) / spanLength;
                return pointOnSpan(span, clamp(local, 0, 1));
            }
            travelled += spanLength;
        }
        return nodes.get(nodes.size() - 1);
    }

    /** Returns the normalized direction of travel at the requested progress. */
    public Point tangentAt(double progress) {
        double epsilon = Math.min(0.002, Math.max(0.0001, 0.25 / length));
        Point before = pointAt(Math.max(0, progress - epsilon));
        Point after = pointAt(Math.min(1, progress + epsilon));
        return after.subtract(before).normalize();
    }

    private Point pointOnSpan(int span, double t) {
        Point from = nodes.get(span);
        Point to = nodes.get(span + 1);
        Point base = Point.lerp(from, to, t);
        double drop = 4.0 * sag * t * (1.0 - t);
        return new Point(base.x(), base.y() - drop, base.z());
    }

    private double spanLength(int span) {
        double result = 0;
        Point previous = pointOnSpan(span, 0);
        for (int i = 1; i <= LENGTH_SAMPLES_PER_SPAN; i++) {
            Point current = pointOnSpan(span, i / (double) LENGTH_SAMPLES_PER_SPAN);
            result += current.subtract(previous).length();
            previous = current;
        }
        return result;
    }

    private double calculateLength() {
        double result = 0;
        for (int i = 0; i < nodes.size() - 1; i++) {
            result += spanLength(i);
        }
        return result;
    }

    private static double clamp(double value, double min, double max) {
        if (!Double.isFinite(value)) return min;
        return Math.max(min, Math.min(max, value));
    }
}
