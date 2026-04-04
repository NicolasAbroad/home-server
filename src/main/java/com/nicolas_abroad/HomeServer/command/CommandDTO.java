package com.nicolas_abroad.HomeServer.command;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class CommandDTO {

    /** Name of executed command */
    @NonNull
    private String command;

    /** Parameters of executed command */
    private String parameters;

    /** Exit code of executed command */
    private Integer exitCode;

    /** Output of executed command */
    private String output;

}
