package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedList;
import java.util.Queue;

public class Main {
    public static void main(String[] args) {
        System.out.printf("Hello and welcome!");

        for (int i = 1; i <= 5; i++) {
            System.out.println("i = " + i);
        }

        // Pila de enteros con ArrayDeque
        Deque<Integer> pila = new ArrayDeque<>();
        pila.push(10);
        pila.push(20);
        pila.push(30);
        System.out.println("Pila (pop): " + pila.pop()); // 30
        System.out.println("Pila (peek): " + pila.peek()); // 20

        // Cola de cadenas con LinkedList
        Queue<String> cola = new LinkedList<>();
        cola.add("uno");
        cola.add("dos");
        cola.add("tres");
        System.out.println("Cola (poll): " + cola.poll()); // uno
        System.out.println("Cola (peek): " + cola.peek()); // dos

        // Cola circular de enteros con arreglo fijo
        CircularQueue circularQueue = new CircularQueue(3);
        circularQueue.enqueue(100);
        circularQueue.enqueue(200);
        circularQueue.enqueue(300);
        System.out.println("Cola circular (dequeue): " + circularQueue.dequeue()); // 100
        circularQueue.enqueue(400);
        System.out.println("Cola circular (peek): " + circularQueue.peek()); // 200
    }
}

// Implementación de cola circular de enteros con arreglo fijo
class CircularQueue {
    private int[] data;
    private int front;
    private int rear;
    private int size;
    private int capacity;

    public CircularQueue(int capacity) {
        this.capacity = capacity;
        data = new int[capacity];
        front = 0;
        rear = -1;
        size = 0;
    }

    public boolean enqueue(int value) {
        if (size == capacity) return false; // Cola llena
        rear = (rear + 1) % capacity;
        data[rear] = value;
        size++;
        return true;
    }

    public Integer dequeue() {
        if (size == 0) return null; // Cola vacía
        int value = data[front];
        front = (front + 1) % capacity;
        size--;
        return value;
    }

    public Integer peek() {
        if (size == 0) return null;
        return data[front];
    }
}