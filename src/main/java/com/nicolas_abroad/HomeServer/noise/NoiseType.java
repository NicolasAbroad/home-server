package com.nicolas_abroad.HomeServer.noise;

import lombok.AllArgsConstructor;
import lombok.Getter;

/** Noise colours that sox can synthesize */
@Getter
@AllArgsConstructor
public enum NoiseType {

    WHITE("whitenoise"),
    PINK("pinknoise"),
    BROWN("brownnoise"),
    TPDF("tpdfnoise");

    /** Name of the sox synth generator */
    private final String soxName;

}
