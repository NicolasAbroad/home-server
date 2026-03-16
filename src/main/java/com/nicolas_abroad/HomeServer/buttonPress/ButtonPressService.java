package com.nicolas_abroad.HomeServer.buttonPress;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class ButtonPressService {

    private ButtonPressDAO buttonPressDAO;

    public Map<String, Long> pressButton(String buttonPressType) {
        ButtonPress buttonPress = new ButtonPress();
        buttonPress.setType(buttonPressType);
        buttonPress.setCreationTimestamp(LocalDateTime.now());
        buttonPressDAO.save(buttonPress);
        return this.getCount(buttonPressType);
    }

    public Map<String, Long> getCount(String buttonPressType) {
        return Map.of(buttonPressType, buttonPressDAO.countByType(buttonPressType));
    }

    public Map<String, Long> getAllCounts() {
        List<String> typeList = buttonPressDAO.findDistinctType();
        return typeList.stream().collect(Collectors.toMap(
                type -> type,
                type -> buttonPressDAO.countByType(type)
        ));
    }

}
