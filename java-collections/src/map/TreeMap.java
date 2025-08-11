package map;

import java.util.Map;

public class TreeMap {
    public static void main(String[] args) {

        System.out.println("TreeMap : ");
        //Map Non Duplicated, sorted , Key : Value

        java.util.TreeMap<Integer, Integer>m = new java.util.TreeMap<>();

        m.put(50, 2);
        m.put(70, 1);
        m.put(20, 3);
        m.put(50, 1);
        m.put(80, m.getOrDefault(80, 0)+1);

        System.out.println(m);
        for(Map.Entry<Integer, Integer> it: m.entrySet()){
            System.out.println(it.getKey() + " : " + it.getValue());
        }
        System.out.println("Freq of 50 is : " + m.get(50));

    }
}
