package datastructure;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class StackTest {

    Stack stack = new Stack();

    @Test
    void stackIsEmptyAtStart() {
        assertTrue(stack.isEmpty());
    }

    @Test
    void pushAddsItem() {
        stack.push(10);
        assertEquals(1, stack.size());
    }

    @Test
    void popReturnsLastItem() {
        stack.push(10);
        stack.push(20);
        assertEquals(20, stack.pop());
    }

    @Test
    void peekSeesTopItem() {
        stack.push(10);
        assertEquals(10, stack.peek());
    }

    @Test
    void sizeCountsItems() {
        stack.push(1);
        stack.push(2);
        stack.push(3);
        assertEquals(3, stack.size());
    }
}