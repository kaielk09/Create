package pl.kamil.createaddon.cableway;

/**
 * Server-tick speed controller for a cableway drive.
 *
 * <p>Input RPM is supplied by the Create integration layer. The controller
 * converts it to a target travel speed and applies acceleration, braking and
 * emergency-stop behavior. It deliberately contains no client state.</p>
 */
public final class CablewaySpeedController {
    private final double blocksPerRotation;
    private final double maxSpeed;
    private final double acceleration;
    private double currentSpeed;
    private double targetSpeed;
    private boolean emergencyStopped;

    public CablewaySpeedController(double blocksPerRotation, double maxSpeed, double acceleration) {
        if (!Double.isFinite(blocksPerRotation) || blocksPerRotation <= 0) {
            throw new IllegalArgumentException("blocksPerRotation must be positive");
        }
        if (!Double.isFinite(maxSpeed) || maxSpeed <= 0) {
            throw new IllegalArgumentException("maxSpeed must be positive");
        }
        if (!Double.isFinite(acceleration) || acceleration <= 0) {
            throw new IllegalArgumentException("acceleration must be positive");
        }
        this.blocksPerRotation = blocksPerRotation;
        this.maxSpeed = maxSpeed;
        this.acceleration = acceleration;
    }

    /** Sets the target from Create shaft speed. Positive RPM moves forward. */
    public void setInputRpm(double rpm) {
        if (!Double.isFinite(rpm) || emergencyStopped) {
            targetSpeed = 0;
            return;
        }
        targetSpeed = clamp(rpm / 60.0 * blocksPerRotation, -maxSpeed, maxSpeed);
    }

    /** Sets a signed speed target directly, useful for station controls and tests. */
    public void setTargetSpeed(double blocksPerSecond) {
        if (emergencyStopped || !Double.isFinite(blocksPerSecond)) {
            targetSpeed = 0;
            return;
        }
        targetSpeed = clamp(blocksPerSecond, -maxSpeed, maxSpeed);
    }

    /** Advance exactly one 20 TPS server tick and return blocks travelled this tick. */
    public double tick() {
        double difference = targetSpeed - currentSpeed;
        double maxDelta = acceleration / 20.0;
        if (Math.abs(difference) <= maxDelta) {
            currentSpeed = targetSpeed;
        } else {
            currentSpeed += Math.copySign(maxDelta, difference);
        }
        if (emergencyStopped) currentSpeed = 0;
        return currentSpeed / 20.0;
    }

    public void emergencyStop() {
        emergencyStopped = true;
        targetSpeed = 0;
        currentSpeed = 0;
    }

    public void resetEmergencyStop() {
        emergencyStopped = false;
        targetSpeed = 0;
    }

    public double currentSpeed() {
        return currentSpeed;
    }

    public double targetSpeed() {
        return targetSpeed;
    }

    public boolean isEmergencyStopped() {
        return emergencyStopped;
    }

    private static double clamp(double value, double min, double max) {
        return Math.max(min, Math.min(max, value));
    }
}
