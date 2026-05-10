package datastructure;

public class Queue {
    int[] items = new int[100];
    int front = 0;
    int back = 0;

    public void enqueue(int item) {
        items[back] = item;
        back++;
    }

    public int dequeue() {
        int item = items[front];
        front++;
        return item;
    }

    public int peek() {
        return items[front];
    }

    public boolean isEmpty() {
        if (front == back) {
            return true;
        } else {
            return false;
        }
    }

    public int size() {
        return back - front;
    }
}