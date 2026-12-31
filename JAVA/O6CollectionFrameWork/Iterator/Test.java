package JAVA.O6CollectionFrameWork.Iterator;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Test {

    static void main(String[] args) {
        List<Integer> list  =new ArrayList<>();

        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        list.add(6);

        Iterator<Integer> iterator  = list.iterator();

        while (iterator.hasNext()){
            int value = iterator.next();
            if (value == 3){
                list.remove(value);
            }
            System.out.println(value);
        }
    }
}

//concurrent Modification Exception.

