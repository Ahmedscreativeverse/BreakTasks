package datastructure;

public class Stack {

        int[] items = new int[100];
        int top = -1;

        public void push(int item) {
            top++;
            items[top] = item;
        }

        public int pop() {
            int item = items[top];
            top--;
            return item;
        }

        public int peek() {
            return items[top];
        }

        public boolean isEmpty() {
            if (top == -1) {
                return true;
            } else {
                return false;
            }
        }

        public int size() {
            return top + 1;
        }
    }

