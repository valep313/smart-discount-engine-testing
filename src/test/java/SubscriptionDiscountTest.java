import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class SubscriptionDiscountTest {
    SubscriptionManager manager = new SubscriptionManager();
    @Test
    void testAge17_ShouldApplyJuniorDiscount() {

        User userTest1 = new User("Mario", 17, "annual", "mariorossi@email.com", "123rt");
        double finalePrice = manager.calculatePrice(userTest1);
        assertEquals(80.0,finalePrice);

    }
    @Test
    void testAge18_ShouldHaveNoDiscount() {

        User userTest1 = new User("Mario", 18, "annual", "mariorossi@email.com", "123rt");
        double finalePrice = manager.calculatePrice(userTest1);
        assertEquals(100.0,finalePrice);

    }
    @Test
    void testAge64_ShouldHaveNoDiscount() {

        User userTest1 = new User("Mario", 64, "annual", "mariorossi@email.com", "123rt");
        double finalePrice = manager.calculatePrice(userTest1);
        assertEquals(100.0,finalePrice);

    }

    @Test
    void testAge65_ShouldApplySeniorDiscount(){
        User userTest1 = new User("Mario", 65, "annual", "mariorossi@email.com", "123rt");
        double finalePrice = manager.calculatePrice(userTest1);
        assertEquals(60.0,finalePrice);
    }
}
