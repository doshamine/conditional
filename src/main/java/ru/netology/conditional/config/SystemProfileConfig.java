package ru.netology.conditional.config;

import org.springframework.boot.autoconfigure.condition.ConditionalOnBooleanProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import ru.netology.conditional.impl.DevProfile;
import ru.netology.conditional.impl.ProductionProfile;
import ru.netology.conditional.interfaces.SystemProfile;

@Configuration
public class SystemProfileConfig {
    @Bean
    @ConditionalOnBooleanProperty(
        name = "netology.profile.dev",
        havingValue = true,
        matchIfMissing = true
    )
    public SystemProfile devProfile() {
        return new DevProfile();
    }

    @Bean
    @ConditionalOnBooleanProperty(
        name = "netology.profile.dev",
        havingValue = false,
        matchIfMissing = true
    )
    public SystemProfile prodProfile() {
        return new ProductionProfile();
    }
}
