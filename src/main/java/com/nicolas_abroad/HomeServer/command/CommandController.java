package com.nicolas_abroad.HomeServer.command;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

@RestController
@AllArgsConstructor
@RequestMapping("/command")
public class CommandController {

    private CommandService commandService;

    @PostMapping()
    public CommandDTO executeCommand(@RequestBody CommandDTO commandDTO) throws IOException, InterruptedException {
        return commandService.executeCommand(commandDTO);
    }

}
