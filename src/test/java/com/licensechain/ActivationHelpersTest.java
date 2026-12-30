package com.licensechain;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.licensechain.exceptions.LicenseChainException;
import org.junit.jupiter.api.Test;

class ActivationHelpersTest {
    @Test
    void rejectsEmptyActivationInputsBeforeCallingTheApi() {
        LicenseChainClient client = new LicenseChainClient("test-api-key");

        LicenseChainException missingKey = assertThrows(
            LicenseChainException.class,
            () -> client.activateDevice(" ", null, null)
        );
        assertTrue(missingKey.getMessage().contains("license_key"));

        LicenseChainException missingToken = assertThrows(
            LicenseChainException.class,
            () -> client.deactivateDevice("KEY-1", " ", null)
        );
        assertTrue(missingToken.getMessage().contains("activation_token"));
    }
}
