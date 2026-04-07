package ru.netology.conditional.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import ru.netology.conditional.impl.DevProfile;
import ru.netology.conditional.impl.ProductionProfile;
import ru.netology.conditional.interfaces.SystemProfile;

@Configuration
public class SystemProfileConfig {
    @Bean
    public SystemProfile devProfile() {
        return new DevProfile();
    }

    @Bean
    public SystemProfile prodProfile() {
        return new ProductionProfile();
    }
}
