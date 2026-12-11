package com.nicolas_abroad.HomeServer.noise;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
@RequestMapping("/noise")
public class NoiseController {

    private NoiseService noiseService;

    @GetMapping
    public NoiseDTO getState() {
        return noiseService.getState();
    }

    @PostMapping("/toggle")
    public NoiseDTO toggle() {
        return noiseService.toggle();
    }

    @PutMapping
    public NoiseDTO update(@RequestBody NoiseDTO noiseDTO) {
        return noiseService.update(noiseDTO);
    }

}
