package pl.kamil.createaddon.cableway;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;

/**
 * Runtime state for one cableway line.
 *
 * <p>This class is the server-side simulation core: it owns cabin progress,
 * start/stop state, direction and emergency-stop state. Minecraft block
 * entities are expected to persist and call this class from their server tick.</p>
 */
public final class CablewayLineController {
    public enum State {
        STOPPED,
        RUNNING,
        EMERGENCY_STOPPED
    }

    public record CabinSnapshot(UUID id, double progress, CablewayRouteGeometry.Point position,
                                CablewayRouteGeometry.Point direction) {}

    private final CablewayRouteGeometry geometry;
    private final CablewaySpeedController speed;
    private final Map<UUID, Double> cabins = new LinkedHashMap<>();
    private State state = State.STOPPED;
    private int direction = 1;

    public CablewayLineController(CablewayRouteGeometry geometry, CablewaySpeedController speed) {
        this.geometry = geometry;
        this.speed = speed;
    }

    public synchronized boolean addCabin(UUID cabinId, double progress) {
        if (cabinId == null || !Double.isFinite(progress) || cabins.containsKey(cabinId) || cabins.size() >= 64) {
            return false;
        }
        cabins.put(cabinId, clamp(progress, 0, 1));
        return true;
    }

    public synchronized boolean removeCabin(UUID cabinId) {
        return cabins.remove(cabinId) != null;
    }

    public synchronized void start(double createRpm) {
        if (state == State.EMERGENCY_STOPPED) return;
        state = State.RUNNING;
        speed.setInputRpm(Math.abs(createRpm) * direction);
    }

    public synchronized void setCreateRpm(double createRpm) {
        if (state != State.RUNNING) {
            speed.setTargetSpeed(0);
            return;
        }
        speed.setInputRpm(Math.abs(createRpm) * direction);
    }

    public synchronized void stop() {
        if (state == State.EMERGENCY_STOPPED) return;
        state = State.STOPPED;
        speed.setTargetSpeed(0);
    }

    public synchronized void reverse() {
        if (state == State.RUNNING) {
            stop();
        }
        direction *= -1;
    }

    public synchronized void emergencyStop() {
        state = State.EMERGENCY_STOPPED;
        speed.emergencyStop();
    }

    public synchronized void resetEmergencyStop() {
        speed.resetEmergencyStop();
        state = State.STOPPED;
    }

    /** Advance the line by one server tick. Returns an immutable cabin snapshot. */
    public synchronized Map<UUID, CabinSnapshot> tick() {
        double travelled = speed.tick();
        if (state == State.EMERGENCY_STOPPED || Math.abs(travelled) < 1.0E-9) {
            return snapshots();
        }

        double progressDelta = travelled / geometry.length();
        boolean reachedEnd = false;
        for (Map.Entry<UUID, Double> entry : cabins.entrySet()) {
            double next = entry.getValue() + progressDelta;
            if (next <= 0 || next >= 1) reachedEnd = true;
            entry.setValue(clamp(next, 0, 1));
        }

        // A terminal stop is fail-safe: the line does not keep driving against
        // an end stop. Station logic can restart it after unloading/boarding.
        if (reachedEnd) stop();
        return snapshots();
    }

    public synchronized Map<UUID, CabinSnapshot> snapshots() {
        Map<UUID, CabinSnapshot> result = new LinkedHashMap<>();
        for (Map.Entry<UUID, Double> entry : cabins.entrySet()) {
            double progress = entry.getValue();
            result.put(entry.getKey(), new CabinSnapshot(entry.getKey(), progress,
                geometry.pointAt(progress), geometry.tangentAt(progress)));
        }
        return Map.copyOf(result);
    }

    public synchronized State state() {
        return state;
    }

    public synchronized int cabinCount() {
        return cabins.size();
    }

    public CablewayRouteGeometry geometry() {
        return geometry;
    }

    private static double clamp(double value, double min, double max) {
        if (!Double.isFinite(value)) return min;
        return Math.max(min, Math.min(max, value));
    }
}
