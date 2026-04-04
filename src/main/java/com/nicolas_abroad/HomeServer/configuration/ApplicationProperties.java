package com.nicolas_abroad.HomeServer.configuration;

import lombok.Data;
import org.springframework.beans.factory.annotation.Value;

@Data
public class ApplicationProperties {

    @Value("${spring.application.name}")
    private String applicationName;

}
