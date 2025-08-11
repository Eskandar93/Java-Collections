package queue;

import java.util.ArrayDeque;
import java.util.Queue;

public class Deque {
    public static void main(String[] args) {
        System.out.println("Deque : ");
        // Like queue but add and remove from the start & end the queue
        //  added/remove from the start & end happen by the ArrayDeque -> class
        java.util.Deque<Integer> dq = new ArrayDeque<>();
        dq.add(50);
        dq.add(20);
        dq.add(30);

        System.out.println("Dq " + dq);
        System.out.println("--------");

        dq.addFirst(10);
        System.out.println("Add First "+dq);
        System.out.println("--------");

        dq.addLast(60);
        System.out.println("Add Last "+ dq);
        System.out.println("--------");

        dq.removeFirst();
        System.out.println("Remove First "+dq);
        System.out.println("--------");

        dq.removeLast();
        System.out.println("Remove Last "+dq);
    }
}
