package HashTable.DoubleLinkedList;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.function.Consumer;

public class MyList<T> implements Iterable<T> {
    ListNode<T> tail;
    ListNode<T> head;
    Integer size;

    public MyList() {
        tail = null;
        head = null;
        size = 0;
    }

    @Override
    public void forEach(Consumer<? super T> action) {
        Iterable.super.forEach(action);
    }

    public MyList(T value) {
        head = new ListNode<T>(value);
        tail = head;
        size = 1;
    }
    public void addToTail(T value) {
        ListNode<T> curr = new ListNode<>(value);
        if (isEmpty()) {
            head = curr;
            tail = head;
            head.next = tail;
            tail.prev = head;
            size = 1;
        }
        else {
            tail.next = curr;
            curr.prev = tail;
            tail = curr;
            size++;
        }
    }
    public void addToHead(T value) {
        ListNode<T> curr = new ListNode<>(value);
        if (isEmpty()) {
            head = curr;
            tail = head;
            head.next = tail;
            tail.prev = head;
            size = 1;
        }
        else {
            curr.next = head;
            head.prev = curr;
            head = curr;
            size++;
        }
    }
    public ListNode<T> get(int i) {
        if (i > size) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int c = 0;
        for (ListNode<T> j = head; j != null ; j = j.next, c++) {
            if (c == i) {
                return j;
            }
        }
        throw new NoSuchElementException();
    }
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            ListNode<T> curr = head;
            @Override
            public boolean hasNext() {
                return curr != null; // Проверяем текущий, не следующий
            }

            @Override
            public T next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }

                T value = curr.value; // Берем значение ТЕКУЩЕГО
                curr = curr.next;  // Потом перемещаемся
                return value;
            }
        };
    }

    public static class ListNode <T> {
        ListNode<T> next;
        ListNode<T> prev;
        T value;

        public ListNode(ListNode<T> next, ListNode<T> prev, T value) {
            this.next = next;
            this.prev = prev;
            this.value = value;
        }
        public ListNode(T value) {
            this.next = null;
            this.prev = null;
            this.value = value;
        }

        @Override
        public String toString() {
            return "ListNode{" +
                    "value=" + value +
                    '}';
        }
    }
}
