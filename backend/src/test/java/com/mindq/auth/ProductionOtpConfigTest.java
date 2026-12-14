package com.mindq.auth;

import com.mindq.auth.config.DevOtpConfig;
import org.junit.jupiter.api.Test;
import org.springframework.mock.env.MockEnvironment;

import static org.junit.jupiter.api.Assertions.*;

class ProductionOtpConfigTest {
    @Test
    void productionAcceptsOnlyNormalVerification() {
        MockEnvironment environment = new MockEnvironment();
        for (String profile : new String[]{"prod", "production"}) {
            environment.setActiveProfiles(profile, "dev");
            assertFalse(new DevOtpConfig(environment, true, false).isActive());
            assertThrows(IllegalStateException.class, () -> new DevOtpConfig(environment, false, false));
            assertThrows(IllegalStateException.class, () -> new DevOtpConfig(environment, true, true));
        }
    }

    @Test
    void shortcutRequiresAnExplicitLocalProfileAndOptIn() {
        MockEnvironment environment = new MockEnvironment();
        assertFalse(new DevOtpConfig(environment, true, true).isActive());
        environment.setActiveProfiles("local");
        assertFalse(new DevOtpConfig(environment, true, false).isActive());
        assertTrue(new DevOtpConfig(environment, true, true).isActive());
    }
}
