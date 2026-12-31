package Lt23_24_25Collection;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class comparableImp {

    public static void main(String[] args) {

        /*
        List<Integer> list = new ArrayList<>();
        list.add(15);
        list.add(8);
        list.add(12);
        list.add(11);
        list.add(4);

        System.out.println(list);

        Collections.sort(list); //15,8,12,11,4
        System.out.println(list); 4,8,11,12,15
         */

        List<Students> student = new ArrayList<>();

        student.add(new Students(19,"Vipul",68));
        student.add(new Students(15,"Shreya",48));
        student.add(new Students(12,"Rajat",58));
        student.add(new Students(12,"Billu",78));
        student.add(new Students(7,"Nikhil",18));

        System.out.println(student);

        Collections.sort(student);
        System.out.println(student);

    }
}
