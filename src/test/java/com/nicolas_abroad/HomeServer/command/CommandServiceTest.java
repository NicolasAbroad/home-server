package com.nicolas_abroad.HomeServer.command;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class CommandServiceTest {

    @InjectMocks
    private CommandService commandService;

    @Test
    void generateCommand() {
        CommandDTO commandDTO = new CommandDTO();
        commandDTO.setCommand("ls");
        commandDTO.setParameters("-la");
        String expected = "ls -la";
        String actual = commandService.generateCommand(commandDTO);
        assertEquals(expected, actual);
    }

    @Test
    void escapeCommandParameters() {
    }

}