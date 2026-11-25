package loyaltypointscheme;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LoyaltyCardTest {
    private LoyaltyCard loyaltyCard;

    @BeforeEach
    void setup() {
        this.loyaltyCard = new LoyaltyCard();
    }

    @Test
    @DisplayName("return the number of point equal to the cost rounded down")
    void test1() {
        loyaltyCard.calcPoints(74);
        assertEquals(74, loyaltyCard.getNumberOfPoints());
    }

    @Test
    @DisplayName("return the number of point equal to the cost rounded down when price is a decimal")
    void test2() {
        loyaltyCard.calcPoints(74.99);
        assertEquals(74, loyaltyCard.getNumberOfPoints());
    }

    @Test
    @DisplayName("throw an error when the amount is less than zero")
    void test3() {
        assertThrows(IllegalArgumentException.class, () -> loyaltyCard.calcPoints(-74.99));
    }

    @Test
    @DisplayName("should give two points for every pound spent above 100")
    void test4() {
        loyaltyCard.calcPoints(143);
        assertEquals(186, loyaltyCard.getNumberOfPoints());
    }

    @Test
    @DisplayName("should give two points for every pound spent above 100")
    void test5() {
        loyaltyCard.calcPoints(2500);
        assertEquals("here is a voucher (VOUCHER £50)", loyaltyCard.calcPoints(100));
    }

}