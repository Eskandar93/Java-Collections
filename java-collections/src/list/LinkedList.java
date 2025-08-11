package list;

import java.util.Iterator;

public class LinkedList {

    public static void main(String[] args) {

        System.out.println("Linked List : ");
        // Linear data structure , not Sorted, Not random access, Duplicated

        java.util.LinkedList l = new java.util.LinkedList();
        l.add(20);
        l.add(40);
        l.add("alex");
        l.add(true);

        Iterator it = l.iterator();
        while(it.hasNext()){
            System.out.println(it.next());
        }

        l.remove("alex");
        System.out.println(l);
    }
}
