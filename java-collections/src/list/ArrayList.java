package list;

public class ArrayList {

    public static void main(String[] args) {

        System.out.println("Array List : ");
        //  Duplicate, Indexed, not Sorted, Random access, Dynamic for add / remove

        java.util.ArrayList l = new java.util.ArrayList<>();
        l.add(10); // = l.add(new Integer(10));
        l.add(20);
        l.add(30);
        l.add(1,"Alex");
        l.add(10);
        l.add(1, "Mark");
        l.set(1, "Jon");
        l.add(0, new Student());
        System.out.println(l);
        l.remove(0);
        System.out.println(l);
        System.out.println(l.get(1));

        /// /////
        // Generic List  Data is the same type
        java.util.ArrayList<Integer> lg = new java.util.ArrayList<>();
        lg.add(10);
        lg.add(20);
        lg.add(30);
        //lg.add("Alex");
    }
}
