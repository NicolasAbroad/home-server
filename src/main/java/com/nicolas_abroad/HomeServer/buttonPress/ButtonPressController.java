package com.nicolas_abroad.HomeServer.buttonPress;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@AllArgsConstructor
@RequestMapping("/button-press")
public class ButtonPressController {

    private ButtonPressService buttonPressService;

    @PostMapping("/{buttonType}")
    public Map<String, Long> pressButton(@PathVariable String buttonType) {
        return buttonPressService.pressButton(buttonType);
    }

    @GetMapping("/{buttonType}")
    public Map<String, Long> getCount(@PathVariable String buttonType) {
        return buttonPressService.getCount(buttonType);
    }

    @GetMapping
    public Map<String, Long> getAllCounts() {
        return buttonPressService.getAllCounts();
    }

}
