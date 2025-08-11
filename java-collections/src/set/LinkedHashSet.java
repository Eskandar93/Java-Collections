package set;

public class LinkedHashSet {

    public static void main(String[] args) {
        System.out.println("Linked hash Set : ");
        // like hash set but add / remove from both sides

        java.util.LinkedHashSet<Integer> l = new java.util.LinkedHashSet<>();
        l.add(100);
        l.add(50);
        l.add(50);
        l.add(10);
        l.add(20);

        System.out.println("l: " + l);

        l.addFirst(30);
        System.out.println("add First: " + l);

        l.addLast(70);
        System.out.println("add Last: " + l);

        l.removeFirst();
        System.out.println("remove First: " + l);

        l.removeLast();
        System.out.println("remove Last: " + l);
    }
}
