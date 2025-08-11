package list;

import java.util.Iterator;

public class Stack {
    public static void main(String[] args) {
        System.out.println("Stack : ");
        // LIFO  -> last in first out

        java.util.Stack s = new java.util.Stack();
        s.push(10);
        s.push(20);
        s.push(30);
        s.push("Alex");

        Iterator it = s.iterator();
        while(it.hasNext()){
            System.out.println(it.next());
        }


        while(!s.isEmpty()){
            System.out.println(s.peek());
            s.pop();
        }
    }
}
