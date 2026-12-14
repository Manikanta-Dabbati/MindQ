package com.mindq.auth.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;
import org.springframework.core.env.Profiles;

/** The local verification shortcut must never be active under a production profile. */
@Configuration
public class DevOtpConfig {
    private final boolean active;

    public DevOtpConfig(Environment environment,
            @Value("${app.otp.enabled:true}") boolean verificationEnabled,
            @Value("${app.otp.bypass-enabled:false}") boolean shortcutEnabled) {
        boolean production = environment.acceptsProfiles(Profiles.of("prod", "production"));
        if (production && (!verificationEnabled || shortcutEnabled)) {
            throw new IllegalStateException("Production requires OTP verification and no development shortcuts");
        }
        active = shortcutEnabled && environment.acceptsProfiles(Profiles.of("local", "dev", "development", "test"));
    }

    public boolean isActive() {
        return active;
    }
}
