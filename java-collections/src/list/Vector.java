package list;

public class Vector {

    public static void main(String[] args) {
        System.out.println("Vector : ");
        // Duplicate, Indexed, not Sorted, Random access, Dynamic for add / remove

        java.util.Vector v = new java.util.Vector();

        v.add(10);
        v.add(20);
        v.add(30);
        v.add("Alex");

        for(Object it: v){
            System.out.println(it);
        }

        System.out.println("element of index 2" + v.get(2));
        System.out.println(v);

        v.remove(2);
        System.out.println(v);
    }
}
