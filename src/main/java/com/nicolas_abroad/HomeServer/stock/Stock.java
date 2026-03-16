package com.nicolas_abroad.HomeServer.stock;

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

/** Stock entity */
@Entity
@Table(name = "stock")
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Stock {

    private static final String SEQUENCE_NAME = "seq_stock_id";

    /** Id */
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = SEQUENCE_NAME)
    @SequenceGenerator(name = SEQUENCE_NAME, sequenceName = SEQUENCE_NAME, allocationSize = 1)
    @Column(name = "id")
    private Integer id;

    /** Stock name */
    @Column(name = "name")
    private String name;

    /** Stock availability */
    @Column(name = "available")
    private Boolean available;

    /** Creation timestamp */
    @Column(name = "creation_timestamp")
    private LocalDateTime creationTimestamp;

    /** Modification timestamp */
    @Column(name = "modification_timestamp")
    private LocalDateTime modificationTimestamp;

}
