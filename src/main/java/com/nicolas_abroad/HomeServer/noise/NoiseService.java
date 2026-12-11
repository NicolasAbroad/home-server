package com.nicolas_abroad.HomeServer.noise;

import com.nicolas_abroad.HomeServer.common.HomeException;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/** Plays generated noise on the local sound card through sox's "play" command */
@Service
public class NoiseService {

    private static final int MIN_VOLUME = 0;
    private static final int MAX_VOLUME = 100;
    private static final long STOP_TIMEOUT_SECONDS = 2;

    /** ALSA device to play on (e.g. hw:0,0), system default if blank */
    private final String device;

    private NoiseType type;
    private int volume;
    private Process process;

    public NoiseService(@Value("${noise.default-type:WHITE}") String defaultType,
                        @Value("${noise.default-volume:30}") int defaultVolume,
                        @Value("${noise.device:}") String device) {
        this.type = parseType(defaultType);
        this.volume = validateVolume(defaultVolume);
        this.device = device;
    }

    public synchronized NoiseDTO getState() {
        return new NoiseDTO(isPlaying(), type.name(), volume);
    }

    public synchronized NoiseDTO toggle() {
        if (isPlaying()) {
            stop();
        } else {
            start();
        }
        return getState();
    }

    public synchronized NoiseDTO update(NoiseDTO noiseDTO) {
        NoiseType newType = noiseDTO.getType() != null ? parseType(noiseDTO.getType()) : type;
        int newVolume = noiseDTO.getVolume() != null ? validateVolume(noiseDTO.getVolume()) : volume;

        boolean changed = newType != type || newVolume != volume;
        type = newType;
        volume = newVolume;

        if (changed && isPlaying()) {
            stop();
            start();
        }
        return getState();
    }

    @PreDestroy
    public synchronized void shutdown() {
        stop();
    }

    /** Starts the noise process, can be overridden in tests */
    Process launch(List<String> command) throws IOException {
        ProcessBuilder processBuilder = new ProcessBuilder(command)
                .redirectErrorStream(true)
                .redirectOutput(ProcessBuilder.Redirect.DISCARD);
        if (device != null && !device.isBlank()) {
            processBuilder.environment().put("AUDIODEV", device);
        }
        return processBuilder.start();
    }

    List<String> buildCommand() {
        String soxVolume = String.format(Locale.ROOT, "%.2f", volume / 100.0);
        return List.of("play", "-q", "-n", "synth", type.getSoxName(), "vol", soxVolume);
    }

    private boolean isPlaying() {
        return process != null && process.isAlive();
    }

    private void start() {
        try {
            process = launch(buildCommand());
        } catch (IOException e) {
            process = null;
            throw new HomeException("noise_start_failed");
        }
    }

    private void stop() {
        if (process == null) {
            return;
        }
        process.destroy();
        try {
            if (!process.waitFor(STOP_TIMEOUT_SECONDS, TimeUnit.SECONDS)) {
                process.destroyForcibly();
            }
        } catch (InterruptedException e) {
            process.destroyForcibly();
            Thread.currentThread().interrupt();
        }
        process = null;
    }

    private static NoiseType parseType(String type) {
        try {
            return NoiseType.valueOf(type.trim().toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException e) {
            throw new HomeException("invalid_noise_type");
        }
    }

    private static int validateVolume(int volume) {
        if (volume < MIN_VOLUME || volume > MAX_VOLUME) {
            throw new HomeException("invalid_volume");
        }
        return volume;
    }

}
