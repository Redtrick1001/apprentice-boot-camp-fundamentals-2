package cartrader;

import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

class BillingTest {
    Billing runner;

    @BeforeEach
    void setUp() {
        runner = new Billing();
    }

    @Test
    @DisplayName("Dealer with 1000 adverts with a 1 enhancement bill should be £50,010")
    void whenDealerSellsHighVolumeWithLittleAdvertsGeneratedCorrectBill() {
        assertEquals(50_010 ,runner.calculateBill(1000, 1, SellerType.DEALER));
    }

    @Test
    @DisplayName("Private seller with 3 adverts with a 2 enhancement bill should be £80")
    void whenPrivateSellsHighVolumeWithLotsAdvertsGeneratedCorrectBill() {
        assertEquals(80 ,runner.calculateBill(3, 2, SellerType.PRIVATE));
    }

    @Test
    @DisplayName("Private seller with 1 adverts with a 1 enhancement bill should be £30")
    void whenPrivateSellsHighVolumeWithLittleAdvertsGeneratedCorrectBill() {
        assertEquals(30 ,runner.calculateBill(1, 1, SellerType.PRIVATE));
    }
}