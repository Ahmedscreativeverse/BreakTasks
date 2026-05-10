package datastructure;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ArrayListTest {

    ArrayList list = new ArrayList();

    @Test
    void listIsEmptyAtStart() {
        assertTrue(list.isEmpty());
    }

    @Test
    void addIncreasesSize() {
        list.add(10);
        assertEquals(1, list.size());
    }

    @Test
    void getReturnsCorrectItem() {
        list.add(10);
        list.add(20);
        list.add(30);
        assertEquals(20, list.get(1));
    }

    @Test
    void removeDecreasesSize() {
        list.add(10);
        list.add(20);
        list.remove(0);
        assertEquals(1, list.size());
    }

    @Test
    void removeShiftsItemsCorrectly() {
        list.add(10);
        list.add(20);
        list.add(30);
        list.remove(0);
        assertEquals(20, list.get(0));
    }

    @Test
    void sizeCountsItems() {
        list.add(1);
        list.add(2);
        list.add(3);
        assertEquals(3, list.size());
    }
}