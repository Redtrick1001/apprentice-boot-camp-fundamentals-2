package cartrader;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BillingTest {
    Billing runner;

    @BeforeEach
    void setUp() {
        runner = new Billing();
    }

    @Test
    void whenDealerSellsHighVolumeWithLittleAdvertsGeneratedCorrectBill() {
        assertEquals(50_010 ,runner.calculateBill(1000, 1, SellerType.DEALER));
    }

    @Test
    void whenPrivateSellsHighVolumeWithLotsAdvertsGeneratedCorrectBill() {
        assertEquals(80 ,runner.calculateBill(3, 2, SellerType.PRIVATE));
    }

    @Test
    void whenPrivateSellsHighVolumeWithLittleAdvertsGeneratedCorrectBill() {
        assertEquals(30 ,runner.calculateBill(1, 1, SellerType.PRIVATE));
    }
}