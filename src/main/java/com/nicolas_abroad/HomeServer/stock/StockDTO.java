package com.nicolas_abroad.HomeServer.stock;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class StockDTO {

    /** Id */
    private Integer id;

    /** Stock name */
    private String name;

    /** Stock availability */
    private Boolean available;

    /** Creation timestamp */
    private LocalDateTime creationTimestamp;

    /** Modification timestamp */
    private LocalDateTime modificationTimestamp;

}
