package loyaltypointscheme;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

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
        loyaltyCard.updatePoints(74);
        assertEquals(74, loyaltyCard.getNumberOfPoints());
    }

    @Test
    @DisplayName("return the number of point equal to the cost rounded down when price is a decimal")
    void test2() {
        loyaltyCard.updatePoints(74.99);
        assertEquals(74, loyaltyCard.getNumberOfPoints());
    }

    @Test
    @DisplayName("throw an error when the amount is less than zero")
    void test3() {
        assertThrows(IllegalArgumentException.class, () -> loyaltyCard.updatePoints(-74.99));
    }

    @Test
    @DisplayName("should give two points for every pound spent above 100")
    void test4() {
        loyaltyCard.updatePoints(143);
        assertEquals(186, loyaltyCard.getNumberOfPoints());
    }

    @Test
    @DisplayName("should give voucher if has more than 5000 points")
    void test5() {
        loyaltyCard.updatePoints(2500);
        assertEquals("here is a voucher (VOUCHER £50)", loyaltyCard.updatePoints(100));
    }

    @Test
    @DisplayName("should have entries for each entries")
    void test6() {
        loyaltyCard.updatePoints(100);
        loyaltyCard.updatePoints(100);
        loyaltyCard.updatePoints(100);
        loyaltyCard.updatePoints(100);
        loyaltyCard.updatePoints(100);
        assertEquals(Map.of(
                LocalDate.now(), List.of(100, 100, 100, 100, 100)
        ), loyaltyCard.getLog());
    }

    @Test
    @DisplayName("should removes old entries")
    void test7() {
        loyaltyCard.updatePoints(100);
        loyaltyCard.updatePoints(100);
        loyaltyCard.updatePoints(100);
        loyaltyCard.updatePoints(100);
        loyaltyCard.updatePoints(100);
        loyaltyCard.removePointsByDate(LocalDate.now());
        assertEquals(Map.of(), loyaltyCard.getLog());
    }

}