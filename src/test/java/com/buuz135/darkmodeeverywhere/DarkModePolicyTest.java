package com.buuz135.darkmodeeverywhere;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
public final class DarkModePolicyTest {
    @Test void modesCycleIncludingOff() {
        for (int i = 0; i < 4; i++) {
            assertEquals(i, DarkModePolicy.validMode(i));
            assertEquals((i + 1) % 4, DarkModePolicy.next(i));
        }
    }
    @Test void invalidModesUseSafeDefault() {
        assertEquals(1, DarkModePolicy.validMode(-1));
        assertEquals(1, DarkModePolicy.validMode(999));
    }
    @Test void darkTextBrightensWithAlphaPreserved() {
        assertEquals(0xffffffff, DarkModePolicy.readableText(0xff404040, true));
        assertEquals(0x80ffffff, DarkModePolicy.readableText(0x80404040, true));
    }
    @Test void otherTextAndOffAreUnchanged() {
        assertEquals(0, DarkModePolicy.readableText(0, true));
        assertEquals(0xff414141, DarkModePolicy.readableText(0xff414141, true));
        assertEquals(0xff001100, DarkModePolicy.readableText(0xff001100, false));
        assertEquals(0xffff0000, DarkModePolicy.readableText(0xffff0000, true));
    }
}
