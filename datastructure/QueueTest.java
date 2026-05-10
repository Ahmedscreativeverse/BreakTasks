package datastructure;


import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

    class QueueTest {

        Queue queue = new Queue();

        @Test
        void queueIsEmptyAtStart() {
            assertTrue(queue.isEmpty());
        }

        @Test
        void enqueueAddsItem() {
            queue.enqueue(10);
            assertEquals(1, queue.size());
        }

        @Test
        void dequeueReturnsFirstItem() {
            queue.enqueue(10);
            queue.enqueue(20);
            assertEquals(10, queue.dequeue()); // first in, first out
        }

        @Test
        void peekSeesFirstItem() {
            queue.enqueue(10);
            assertEquals(10, queue.peek());
        }

        @Test
        void sizeCountsItems() {
            queue.enqueue(1);
            queue.enqueue(2);
            queue.enqueue(3);
            assertEquals(3, queue.size());
        }
    }