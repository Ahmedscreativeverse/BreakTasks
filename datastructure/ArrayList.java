package datastructure;

public class ArrayList {
    int[] items = new int[100];
    int size = 0;

    public void add(int item) {
        items[size] = item;
        size++;
    }

    public int get(int index) {
        return items[index];
    }

    public void remove(int index) {
        for (int value = index; value < size - 1; value++) {
            items[value] = items[value + 1];
        }
        size--;
    }

    public boolean isEmpty() {
        if (size == 0) {
            return true;
        } else {
            return false;
        }
    }

    public int size() {
        return size;
    }
}