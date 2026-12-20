package mn.edu.must.sqat;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class TicketPricingTest {


    private final TicketPricing tp = new TicketPricing();

    @Test
    @DisplayName("3 настай хүүхэд үнэгүй")
    void toddlerFree() {
        assertEquals(0, tp.basePrice(3));
    }

    @Test
    @DisplayName("12 настай хүүхэд 5000")
    void childPrice() {
        assertEquals(5000, tp.basePrice(12));
    }

    @Test
    @DisplayName("30 настай том хүн 10000")
    void adultPrice() {
        assertEquals(10000, tp.basePrice(30));
    }

    @Test
    @DisplayName("70 настай ахмад 4000")
    void seniorPrice() {
        assertEquals(4000, tp.basePrice(70));
    }

    @Test
    @DisplayName("Сөрөг насанд алдаа үүснэ")
    void negativeAgeThrows() {
        assertThrows(IllegalArgumentException.class, () -> tp.basePrice(-1));
    }

    @Test
    @DisplayName("Бүлгийн хэмжээ 0 бол алдаа үүснэ")
    void zeroGroupThrows() {
        assertThrows(IllegalArgumentException.class, () -> tp.finalPrice(30, false, 0));
    }

    @Test
    @DisplayName("Амралтын өдөр үнэ нэмэгдэнэ")
    void weekendCostsMore() {
        assertTrue(tp.finalPrice(30, true, 1) > tp.finalPrice(30, false, 1));
    }

    @Test
    @DisplayName("10 хүний бүлэгт ажлын өдөр 15 хувийн хөнгөлөлттэй")
    void groupDiscountWeekday() {
        assertEquals(8500, tp.finalPrice(30, false, 10));
    }

    @Test
    @DisplayName("0 настай хүүхэд үнэгүй")
    void newbornIsFree() {
        assertEquals(0, tp.basePrice(0));
    }

    @Test
    @DisplayName("5 настай хүүхэд үнэгүй")
    void ageFiveIsFree() {
        assertEquals(0, tp.basePrice(5));
    }

    @Test
    @DisplayName("6 настай хүүхэд 5000")
    void ageSixGetsChildPrice() {
        assertEquals(5000, tp.basePrice(6));
    }

    @Test
    @DisplayName("17 настай хүүхэд 5000")
    void ageSeventeenGetsChildPrice() {
        assertEquals(5000, tp.basePrice(17));
    }

    @Test
    @DisplayName("18 настай том хүн 10000")
    void ageEighteenGetsAdultPrice() {
        assertEquals(10000, tp.basePrice(18));
    }

    @Test
    @DisplayName("64 настай том хүн 10000")
    void ageSixtyFourGetsAdultPrice() {
        assertEquals(10000, tp.basePrice(64));
    }

    @Test
    @DisplayName("65 настай ахмад 4000")
    void ageSixtyFiveGetsSeniorPrice() {
        assertEquals(4000, tp.basePrice(65));
    }

    @Test
    @DisplayName("120 настай хүн хүчинтэй")
    void ageOneHundredTwentyIsValid() {
        assertEquals(4000, tp.basePrice(120));
    }

    @Test
    @DisplayName("121 настай хүн хүчингүй")
    void ageOneHundredTwentyOneThrows() {
        assertThrows(IllegalArgumentException.class, () -> tp.basePrice(121));
    }

    @Test
    @DisplayName("Амралтын өдөр яг 20 хувийн нэмэгдэлтэй")
    void weekendAddsExactlyTwentyPercent() {
        assertEquals(12000, tp.finalPrice(30, true, 1));
    }

    @Test
    @DisplayName("9 хүний бүлэгт хөнгөлөлт үйлчлэхгүй")
    void groupOfNineGetsNoDiscount() {
        assertEquals(10000, tp.finalPrice(30, false, 9));
    }
}
