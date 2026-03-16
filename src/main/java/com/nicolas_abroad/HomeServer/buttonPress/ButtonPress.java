package com.nicolas_abroad.HomeServer.buttonPress;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/** Button press entity */
@Entity
@Table(name = "button_press")
@NoArgsConstructor
@AllArgsConstructor
@Data
public class ButtonPress {

    private static final String SEQUENCE_NAME = "seq_button_press_id";

    /** Id */
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = SEQUENCE_NAME)
    @SequenceGenerator(name = SEQUENCE_NAME, sequenceName = SEQUENCE_NAME, allocationSize = 1)
    @Column(name = "id")
    private int id;

    /** Type of button press */
    @Column(name = "type")
    private String type;

    /** Creation timestamp */
    @Column(name = "creation_timestamp")
    private LocalDateTime creationTimestamp;

}
