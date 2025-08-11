package queue;

import java.util.LinkedList;

public class Queue {
    public static void main(String[] args) {

        System.out.println("Queue :");
        // FIFO first in first out

        java.util.Queue q = new LinkedList();
        q.add(50);
        q.add(20);
        q.add(30);
        q.add(10);

        // offer() used to insert element
        q.offer(80);

        while(!q.isEmpty()) {
            System.out.println(q.poll());
        }
    }
}
