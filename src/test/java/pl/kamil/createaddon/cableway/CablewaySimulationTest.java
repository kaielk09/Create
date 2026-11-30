package pl.kamil.createaddon.cableway;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Map;
import java.util.UUID;
import org.junit.jupiter.api.Test;

class CablewaySimulationTest {
    @Test
    void straightRouteHasExpectedLengthAndMidpoint() {
        CablewayRouteGeometry route = new CablewayRouteGeometry(
            java.util.List.of(new CablewayRouteGeometry.Point(0, 64, 0),
                              new CablewayRouteGeometry.Point(10, 64, 0)), 0);

        assertEquals(10.0, route.length(), 0.02);
        assertEquals(5.0, route.pointAt(0.5).x(), 0.02);
        assertEquals(64.0, route.pointAt(0.5).y(), 0.02);
    }

    @Test
    void sagDropsCableAtSpanMidpoint() {
        CablewayRouteGeometry route = new CablewayRouteGeometry(
            java.util.List.of(new CablewayRouteGeometry.Point(0, 70, 0),
                              new CablewayRouteGeometry.Point(10, 70, 0)), 2);

        assertEquals(68.0, route.pointAt(0.5).y(), 0.03);
        assertEquals(70.0, route.pointAt(0).y(), 0.001);
        assertEquals(70.0, route.pointAt(1).y(), 0.001);
    }


    @Test
    void multiSpanRouteSamplesAcrossJunctions() {
        CablewayRouteGeometry route = new CablewayRouteGeometry(
            java.util.List.of(new CablewayRouteGeometry.Point(0, 64, 0),
                              new CablewayRouteGeometry.Point(10, 64, 0),
                              new CablewayRouteGeometry.Point(10, 64, 10)), 0);

        assertEquals(20.0, route.length(), 0.03);
        assertEquals(10.0, route.pointAt(0.5).x(), 0.02);
        assertEquals(5.0, route.pointAt(0.75).z(), 0.02);
        assertEquals(0.0, route.pointAt(-1).x(), 0.001);
        assertEquals(10.0, route.pointAt(2).z(), 0.001);
    }

    @Test
    void rejectsInvalidRouteInput() {
        assertThrows(IllegalArgumentException.class, () ->
            new CablewayRouteGeometry(java.util.List.of(
                new CablewayRouteGeometry.Point(0, 0, 0)), 0));
        assertThrows(IllegalArgumentException.class, () ->
            new CablewayRouteGeometry(java.util.List.of(
                new CablewayRouteGeometry.Point(0, 0, 0),
                new CablewayRouteGeometry.Point(0, 0, 0)), 0));
        assertThrows(IllegalArgumentException.class, () ->
            new CablewayRouteGeometry(java.util.List.of(
                new CablewayRouteGeometry.Point(0, 0, 0),
                new CablewayRouteGeometry.Point(1, 0, 0)), Double.NaN));
    }

    @Test
    void speedControllerAcceleratesAndEmergencyStopIsImmediate() {
        CablewaySpeedController controller = new CablewaySpeedController(1, 3, 2);
        controller.setInputRpm(60);

        double travelled = 0;
        for (int i = 0; i < 10; i++) travelled += controller.tick() / 20.0;
        assertEquals(1.0, controller.currentSpeed(), 0.001);
        assertTrue(travelled > 0);

        controller.emergencyStop();
        assertEquals(0.0, controller.currentSpeed(), 0.0);
        assertEquals(0.0, controller.tick(), 0.0);
        assertTrue(controller.isEmergencyStopped());
    }

    @Test
    void lineMovesCabinsAndStopsAtRouteEnd() {
        CablewayRouteGeometry route = new CablewayRouteGeometry(
            java.util.List.of(new CablewayRouteGeometry.Point(0, 64, 0),
                              new CablewayRouteGeometry.Point(10, 64, 0)), 0);
        CablewayLineController line = new CablewayLineController(
            route, new CablewaySpeedController(1, 2, 20));
        UUID cabin = UUID.randomUUID();

        assertTrue(line.addCabin(cabin, 0));
        assertFalse(line.addCabin(cabin, 0.5));
        assertFalse(line.addCabin(UUID.randomUUID(), Double.NaN));
        UUID outOfRange = UUID.randomUUID();
        assertTrue(line.addCabin(outOfRange, 1.5));
        assertEquals(1.0, line.snapshots().get(outOfRange).progress(), 0.0);
        assertTrue(line.removeCabin(outOfRange));
        line.start(60);

        Map<UUID, CablewayLineController.CabinSnapshot> snapshot = line.tick();
        assertTrue(snapshot.get(cabin).progress() > 0);

        for (int i = 0; i < 500 && line.state() == CablewayLineController.State.RUNNING; i++) {
            snapshot = line.tick();
        }
        assertEquals(CablewayLineController.State.STOPPED, line.state());
        assertEquals(1.0, snapshot.get(cabin).progress(), 0.0001);
    }

    @Test
    void emergencyStopFreezesCabinImmediately() {
        CablewayRouteGeometry route = new CablewayRouteGeometry(
            java.util.List.of(new CablewayRouteGeometry.Point(0, 64, 0),
                              new CablewayRouteGeometry.Point(100, 64, 0)), 0);
        CablewayLineController line = new CablewayLineController(
            route, new CablewaySpeedController(1, 2, 20));
        UUID cabin = UUID.randomUUID();
        line.addCabin(cabin, 0.5);
        line.start(60);
        line.tick();

        line.emergencyStop();
        double stoppedAt = line.snapshots().get(cabin).progress();
        line.tick();
        assertEquals(stoppedAt, line.snapshots().get(cabin).progress(), 0.0);
        assertEquals(CablewayLineController.State.EMERGENCY_STOPPED, line.state());
    }
}
