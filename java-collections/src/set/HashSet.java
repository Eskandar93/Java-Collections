package set;

import java.util.Iterator;

public class HashSet {
    public static void main(String[] args) {
        //Set Not Duplicate, Non Index

        System.out.println("Set : ");
        java.util.HashSet s = new java.util.HashSet();
        s.add(10);
        s.add(20);
        s.add(30);
        s.add("Alex");
        s.add(10);
        s.remove(20);
        Iterator it = s.iterator();
        while (it.hasNext()){
            System.out.println(it.next());
        }
        System.out.println(s);
        System.out.println(s.isEmpty());
        System.out.println(s.contains("Alex"));
    }
}
