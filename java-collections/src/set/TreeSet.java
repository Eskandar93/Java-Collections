package set;

public class TreeSet {
    public static void main(String[] args) {

        System.out.println("Sorted Set : ");
        // TreeSet Sorted, non Indexed

        java.util.TreeSet t = new java.util.TreeSet();
        t.add(100);
        t.add(5);
        t.add(10);
        t.add(1000);
        t.add(2);
        t.add(1);
        //t.add("Alex");
        System.out.println(t);

        java.util.TreeSet t2 = new java.util.TreeSet();
        t2.add("Osama");
        t2.add("Bob");
        t2.add("Kim");
        t2.add("David");
        t2.add("Alex");
        System.out.println(t2);

    }
}
