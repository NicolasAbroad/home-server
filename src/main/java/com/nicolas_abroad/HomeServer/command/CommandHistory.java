package com.nicolas_abroad.HomeServer.command;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/** Command history entity */
@Entity
@Table(name = "command_history")
@NoArgsConstructor
@AllArgsConstructor
@Data
public class CommandHistory {

    private static final String SEQUENCE_NAME = "seq_command_history_id";

    /** Id */
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = SEQUENCE_NAME)
    @SequenceGenerator(name = SEQUENCE_NAME, sequenceName = SEQUENCE_NAME, allocationSize = 1)
    @Column(name = "id")
    private int id;

    /** Executed command */
    @Column(name = "command")
    private String command;

    /** Parameters of executed command */
    @Column(name = "parameters")
    private String parameters;

    /** Creation timestamp */
    @Column(name = "creation_timestamp")
    private LocalDateTime creationTimestamp;

}
