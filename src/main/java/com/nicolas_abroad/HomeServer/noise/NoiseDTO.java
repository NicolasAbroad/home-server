package com.nicolas_abroad.HomeServer.noise;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class NoiseDTO {

    /** Whether noise is currently playing (read only) */
    private Boolean playing;

    /** Noise type, see {@link NoiseType} (case insensitive) */
    private String type;

    /** Volume, from 0 to 100 */
    private Integer volume;

}
