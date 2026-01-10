package Heap;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

public class MinHeap <T> {
//    public List<T> heap;
//
//    public MinHeap(List<T> heap) {
//        this.heap = heap;
//    }
//
//    public T peek() {
//        return heap.getFirst();
//    }
//
//    public void add(T value) {
//        heap.add(value);
//    }
//
//    public void pop() {
//        swap(0, heap.size() - 1);
//        heap.removeLast();
//        shiftDown(0);
//    }
//
//    public void push(T value) {
//        heap.add(value);
//        shiftUp(heap.size() -1);
//    }
//
//    public void heapify() {
//        for (int i = heap.size() / 2; i >= 0; i--) {
//            shiftDown(i);
//        }
//    }
//
//    private void shiftUp(int i) {
//        if (i >= heap.size() || i <= 0) {
//            return;
//        }
//        int parentIdx = (i - 1) / 2;
//        if (heap.get(i) < heap.get(parentIdx).com) {
//            swap(i, parentIdx);
//        }
//        shiftUp(parentIdx);
//    }
//
//    private void shiftDown(int i) {
//        if (i > heap.size() || i < 0) {
//            return;
//        }
//        int childOne = (i * 2) + 1<heap.size()?(i * 2) + 1:i;
//        int childTwo = (i * 2) + 2<heap.size()?(i * 2) + 2:i;
//
//
//        if (heap.get(i) > heap.get(childOne) && heap.get(i) > heap.get(childTwo)) {
//            if (heap.get(childOne) < heap.get(childTwo)) {
//                swap(i, childOne);
//                shiftDown(childOne);
//            }
//            else {
//                swap(i, childTwo);
//                shiftDown(childTwo);
//            }
//        }
//        else if (heap.get(i) > heap.get(childOne)) {
//            swap(i, childOne);
//            shiftDown(childOne);
//        }
//        else if (heap.get(i) > heap.get(childTwo)) {
//            swap(i, childTwo);
//            shiftDown(childTwo);
//        }
//    }
//
//    private void swap(Integer i, Integer j) {
//        Integer t = heap.get(j);
//        heap.set(j, heap.get(i));
//        heap.set(i, t);
//    }

}
