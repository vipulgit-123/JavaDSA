package Lt23_24_25Collection;

import java.util.LinkedHashSet;
import java.util.Set;

public class LinkedHashSetBasics {
    public static void main(String[] args) {

        Set<Integer> set1 = new LinkedHashSet<>();
        Set<Integer> set2 = new LinkedHashSet<>();

        set1.add(10);
        set1.add(20);
        set1.add(50);
        set1.add(20);
        set1.add(70);
        set1.add(10);
        set1.add(60);

        System.out.println(set1);

        set2.add(10);
        set2.add(30);
        set2.add(70);

        System.out.println(set2);

        set1.retainAll(set2);

        System.out.println("Set1 after using retain : "+set1);

        System.out.println(set1.containsAll(set2));

    }
}
