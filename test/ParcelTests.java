import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ParcelTests {

    @Test
    void testCalculateDeliveryCost_StandardParcel() {
        Parcel p = new StandardParcel("Книга", 5, "ул. Ленина, 1", 10);
        assertEquals(10, p.calculateDeliveryCost()); // 5 * 2 = 10
    }

    @Test
    void testCalculateDeliveryCost_FragileParcel() {
        Parcel p = new FragileParcel("Ваза", 3, "пр. Мира, 5", 12);
        assertEquals(12, p.calculateDeliveryCost()); // 3 * 4 = 12
    }

    @Test
    void testCalculateDeliveryCost_PerishableParcel() {
        Parcel p = new PerishableParcel("Ягоды", 2, "ул. Садовая, 3", 14, 3);
        assertEquals(6, p.calculateDeliveryCost()); // 2 * 3 = 6
    }

    @Test
    void testIsExpired_NotExpired() {
        PerishableParcel p = new PerishableParcel("Молоко", 1, "ул. Молочная, 2", 10, 5);
        // 10 + 5 = 15, текущий день 14 -> не просрочено
        assertFalse(p.isExpired(14));
    }

    @Test
    void testIsExpired_Expired() {
        PerishableParcel p = new PerishableParcel("Молоко", 1, "ул. Молочная, 2", 10, 3);
        // 10 + 3 = 13, текущий день 14 -> просрочено
        assertTrue(p.isExpired(14));
    }

    @Test
    void testIsExpired_Boundary() {
        PerishableParcel p = new PerishableParcel("Сыр", 1, "ул. Сырная, 1", 5, 10);
        // 5 + 10 = 15, текущий день 15 -> ровно в срок, не просрочено
        assertFalse(p.isExpired(15));
        // текущий день 16 -> просрочено
        assertTrue(p.isExpired(16));
    }

    @Test
    void testParcelBox_AddWithinWeight() {
        ParcelBox<StandardParcel> box = new ParcelBox<>(10);
        StandardParcel p1 = new StandardParcel("Книга 1", 3, "адрес 1", 1);
        StandardParcel p2 = new StandardParcel("Книга 2", 4, "адрес 2", 2);

        box.addParcel(p1);
        box.addParcel(p2);

        assertEquals(2, box.getAllParcels().size());
        assertEquals(7, box.getCurrentWeight());
    }

    @Test
    void testParcelBox_WeightExceeded() {
        ParcelBox<StandardParcel> box = new ParcelBox<>(5);
        StandardParcel p1 = new StandardParcel("Тяжёлая коробка", 6, "адрес", 1);

        box.addParcel(p1); // не должна добавиться

        assertEquals(0, box.getAllParcels().size());
        assertEquals(0, box.getCurrentWeight());
    }
}
