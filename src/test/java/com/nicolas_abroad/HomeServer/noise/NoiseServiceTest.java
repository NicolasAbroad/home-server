package com.nicolas_abroad.HomeServer.noise;

import com.nicolas_abroad.HomeServer.common.HomeException;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class NoiseServiceTest {

    /** Runs a harmless long-lived process instead of sox, and records the commands */
    static class TestNoiseService extends NoiseService {
        final List<List<String>> commands = new ArrayList<>();
        final List<Process> processes = new ArrayList<>();
        boolean failLaunch;

        TestNoiseService() {
            super("WHITE", 30, "");
        }

        @Override
        Process launch(List<String> command) throws IOException {
            if (failLaunch) {
                throw new IOException("play not found");
            }
            commands.add(command);
            Process process = new ProcessBuilder("sleep", "60").start();
            processes.add(process);
            return process;
        }
    }

    private TestNoiseService service;

    @BeforeEach
    void setUp() {
        service = new TestNoiseService();
    }

    @AfterEach
    void tearDown() {
        service.shutdown();
    }

    @Test
    void initialStateUsesDefaults() {
        NoiseDTO state = service.getState();
        assertFalse(state.getPlaying());
        assertEquals("WHITE", state.getType());
        assertEquals(30, state.getVolume());
    }

    @Test
    void toggleStartsThenStops() {
        assertTrue(service.toggle().getPlaying());
        assertEquals(List.of("play", "-q", "-n", "synth", "whitenoise", "vol", "0.30"), service.commands.getFirst());

        Process process = service.processes.getFirst();
        assertFalse(service.toggle().getPlaying());
        assertFalse(process.isAlive());
    }

    @Test
    void updateWhileStoppedOnlyStoresSettings() {
        NoiseDTO state = service.update(new NoiseDTO(null, "brown", 75));
        assertFalse(state.getPlaying());
        assertEquals("BROWN", state.getType());
        assertEquals(75, state.getVolume());
        assertTrue(service.commands.isEmpty());

        service.toggle();
        assertEquals(List.of("play", "-q", "-n", "synth", "brownnoise", "vol", "0.75"), service.commands.getFirst());
    }

    @Test
    void updateWhilePlayingRestartsWithNewSettings() {
        service.toggle();
        Process first = service.processes.getFirst();

        NoiseDTO state = service.update(new NoiseDTO(null, "PINK", 50));
        assertTrue(state.getPlaying());
        assertFalse(first.isAlive());
        assertEquals(List.of("play", "-q", "-n", "synth", "pinknoise", "vol", "0.50"), service.commands.get(1));
    }

    @Test
    void updateWithSameSettingsDoesNotRestart() {
        service.toggle();
        service.update(new NoiseDTO(null, "white", 30));
        assertEquals(1, service.commands.size());
    }

    @Test
    void updateOnlyVolumeKeepsType() {
        service.update(new NoiseDTO(null, "PINK", null));
        NoiseDTO state = service.update(new NoiseDTO(null, null, 10));
        assertEquals("PINK", state.getType());
        assertEquals(10, state.getVolume());
    }

    @Test
    void invalidVolumeIsRejected() {
        HomeException e = assertThrows(HomeException.class, () -> service.update(new NoiseDTO(null, null, 101)));
        assertEquals("invalid_volume", e.getMessage());
        assertThrows(HomeException.class, () -> service.update(new NoiseDTO(null, null, -1)));
        assertEquals(30, service.getState().getVolume());
    }

    @Test
    void invalidTypeIsRejectedWithoutChangingVolume() {
        HomeException e = assertThrows(HomeException.class, () -> service.update(new NoiseDTO(null, "purple", 80)));
        assertEquals("invalid_noise_type", e.getMessage());
        assertEquals(30, service.getState().getVolume());
    }

    @Test
    void launchFailureIsReported() {
        service.failLaunch = true;
        HomeException e = assertThrows(HomeException.class, service::toggle);
        assertEquals("noise_start_failed", e.getMessage());
        assertFalse(service.getState().getPlaying());
    }

    @Test
    void stateReflectsProcessExitingOnItsOwn() throws InterruptedException {
        service.toggle();
        Process process = service.processes.getFirst();
        process.destroy();
        process.waitFor();
        assertFalse(service.getState().getPlaying());
    }

}
