package ucu.edu.ua;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import ucu.edu.ua.Task1.ATM;

class ATMTest {

    @Test
    void testAtmProcessValidAmount() {
        ATM atm = new ATM();
        Assertions.assertDoesNotThrow(() -> atm.process(1600));
    }

    @Test
    void testAtmProcessInvalidAmount() {
        ATM atm = new ATM();
        Assertions.assertThrows(IllegalArgumentException.class, () -> atm.process(125));
    }
}
