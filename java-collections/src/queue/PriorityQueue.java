package queue;

public class PriorityQueue {
    public static void main(String[] args) {
        System.out.println("PriorityQueue : ");
        // sorting, Duplicated

        java.util.PriorityQueue<Integer>pq = new java.util.PriorityQueue<>();
        pq.add(80);
        pq.add(20);
        pq.add(30);
        pq.add(30);
        pq.add(90);
        pq.add(10);

        System.out.println("size is: " + pq.size());
        System.out.println(pq.peek());
        // poll() to find the in-order element and remove it
        System.out.println(pq.poll());

        System.out.println("---------------");

        System.out.println("size is: " + pq.size());
        while(!pq.isEmpty()){
            System.out.println(pq.peek());
            pq.remove();
        }
    }
}
