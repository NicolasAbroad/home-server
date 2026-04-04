package com.nicolas_abroad.HomeServer.command;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

@Service
@AllArgsConstructor
public class CommandService {

    private CommandHistoryDAO commandHistoryDAO;

    public CommandDTO executeCommand(CommandDTO commandDTO) throws IOException, InterruptedException {
        ProcessBuilder builder = new ProcessBuilder();
        List<String> command = new ArrayList<>();
        if (isLinux()) {
            command.add("sh");
            command.add("-c");
            command.add(generateCommand(commandDTO));
        } else if (isWindows()) {
            command.add("cmd.exe");
            command.add("/c");
            command.add(generateCommand(commandDTO));
        }
        builder.command(command);

        Path directory = Path.of(System.getProperty("user.home"));
        Path outDirectory = directory.resolve("output");
        builder.directory(outDirectory.toFile());
        Process process = builder.start();

        String stdout = getStreamOutput(process, Process::getInputStream);
        String stderr = getStreamOutput(process, Process::getErrorStream);

        int exitCode = process.waitFor();
        commandDTO.setExitCode(exitCode);
        if (exitCode == 0) {
            commandDTO.setOutput(stdout);
        } else {
            commandDTO.setOutput(stderr);
        }
        return commandDTO;
    }

    String generateCommand(CommandDTO commandDTO) {
        String command = commandDTO.getCommand();
        String parameters = commandDTO.getParameters();
        return String.join(" ", escapeCommandParameters(command), escapeCommandParameters(parameters)).trim();
    }

    String escapeCommandParameters(String s) {
        if (s.matches(".*[;&|`$()\\[\\]{}].*")) {
            throw new IllegalArgumentException("Invalid command/parameter: " + s);
        }
        return s.replace("\"", "\\\"");
    }

    private String getSystemName() {
        return System.getProperty("os.name").toLowerCase();
    }

    private boolean isLinux() {
        return getSystemName().startsWith("linux");
    }

    private boolean isWindows() {
        return getSystemName().startsWith("windows");
    }

    private String getStreamOutput(Process process, Function<Process, InputStream> getter) throws IOException {
        StringBuilder output = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(getter.apply(process)))) {
            String line;
            while ((line = reader.readLine()) != null) {
                output.append(line);
                output.append(System.lineSeparator());
            }
        }
        return output.toString();
    }

}
